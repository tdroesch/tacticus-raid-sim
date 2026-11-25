package tacticus

import scala.io.Source

object Main {
  def main(args: Array[String]): Unit = {
    if (args.isEmpty) {
      println("Usage: tacticus <command> [options]")
      println("Commands: SingleAttack, TeamRound, Battle, Permutations")
      System.exit(1)
    }
    val command = args(0)
    command match {
      case "SingleAttack" => parseSingleAttack(args)
      case "TeamRound"    => parseTeamRound(args)
      case "Battle"       => parseBattle(args)
      case "Permutations" => parsePermutations(args)
      case _              => println(s"Unknown command: $command"); System.exit(1)
    }
  }
  private def parseSingleAttack(args: Array[String]): Unit = {
    val charId = findOptionValue(args, "--char").map(_.toInt).getOrElse(1)
    val abilitiesStr = findOptionValue(args, "--abilities").getOrElse("")
    val abilityIds = Config.parseAbilitiesString(abilitiesStr)
    val teamPath = findOptionValue(args, "--team-file-path").getOrElse("teams.csv")
    val team = loadTeam(teamPath)
    val result = SingleAttack.apply(charId, team, abilityIds)
    println(s"Character ${result.characterId}: Total Damage: ${result.totalDamage}")
  }
  private def parseTeamRound(args: Array[String]): Unit = {
    val teamPath = findOptionValue(args, "--team-file-path").getOrElse("teams.csv")
    val abilitiesStr = findOptionValue(args, "--abilities").getOrElse("")
    val abilityIds = Config.parseAbilitiesString(abilitiesStr)
    val team = loadTeam(teamPath)
    val result = TeamRound.calculate(team, abilityIds)
    println(s"Team: ${result.teamComposition.mkString(", ")} Total Damage: ${result.totalDamage}")
  }
  private def parseBattle(args: Array[String]): Unit = {
    val teamPath = findOptionValue(args, "--team-file-path").getOrElse("teams.csv")
    val abilitiesStr = findOptionValue(args, "--abilities").getOrElse("")
    val abilityIds = Config.parseAbilitiesString(abilitiesStr)
    val rounds = findOptionValue(args, "--rounds").map(_.toInt).getOrElse(6)
    val targetId = findOptionValue(args, "--target-id").map(_.toInt).getOrElse(1)
    val team = loadTeam(teamPath)
    val result = Battle.simulate(team, abilityIds, rounds, targetId)
    println(s"Battle vs Target ${result.targetId}: Total Damage: ${result.totalDamage}")
  }
  private def parsePermutations(args: Array[String]): Unit = {
    val mode =
      findOption(args, "--teams-permute", "--abilities-permute", "--battles-permute").getOrElse("")
    mode match {
      case "--teams-permute" =>
        val charsStr = findOptionValue(args, "--characters").getOrElse("")
        val chars = Config.parseAbilitiesString(charsStr)
        val abilitiesStr = findOptionValue(args, "--abilities").getOrElse("")
        val abilityIds = Config.parseAbilitiesString(abilitiesStr)
        val output = findOptionValue(args, "--output").getOrElse("results.csv")
        val data = Permutations.generateTeamPermutations(chars, abilityIds)
        Permutations.writeTeamPermutationsToFile(output, data)
        println(s"Wrote ${data.size} permutations to $output")
      case "--abilities-permute" =>
        val teamPath = findOptionValue(args, "--teams-file").getOrElse("teams.csv")
        val output = findOptionValue(args, "--output").getOrElse("results.csv")
        val teamList = Config.loadTeamFromCsv(teamPath).map(t => Team(List.empty[Character]))
        val resultData = Permutations.generateAbilityPermutations(teamList)
        Permutations.writeTeamPermutationsToFile(output, resultData)
        println(s"Wrote ${resultData.size} permutations to $output")
      case "--battles-permute" =>
        val teamId = findOptionValue(args, "--team").map(_.toInt).getOrElse(1)
        val abilitiesStr = findOptionValue(args, "--abilities").getOrElse("")
        val abilityIds = Config.parseAbilitiesString(abilitiesStr)
        val targetsStr = findOptionValue(args, "--targets").getOrElse("")
        val targetIds = Config.parseAbilitiesString(targetsStr)
        val rounds = findOptionValue(args, "--rounds").map(_.toInt).getOrElse(6)
        val output = findOptionValue(args, "--output").getOrElse("results.csv")
        val teamInstance = Team(List.empty[Character])
        val resultData =
          Permutations.generateBattlePermutations(teamInstance, abilityIds, targetIds, rounds)
        Permutations.writeBattlePermutationsToFile(output, resultData)
        println(s"Wrote ${resultData.size} battles to $output")
      case _ => println("Unknown permutation mode")
    }
  }
  private def findOptionValue(args: Array[String], option: String): Option[String] = {
    val index = args.indexOf(option)
    if (index >= 0 && index + 1 < args.length) Some(args(index + 1)) else None
  }
  private def findOption(args: Array[String], options: String*): Option[String] = {
    options.find(args.contains)
  }
  private def loadTeam(filePath: String): Team = {
    val lines = Source.fromFile(filePath).getLines().toList
    val dataLines = lines.drop(1)
    val chars = dataLines
      .take(5)
      .map(line => {
        val parts = line.split(",")
        Character(
          parts(0).toInt,
          parts(1),
          parts(2).toInt,
          parts(3).toInt,
          parts(4).toInt,
          List.empty[Equipment],
          List.empty[Ability]
        )
      })
    Team(chars)
  }
}
