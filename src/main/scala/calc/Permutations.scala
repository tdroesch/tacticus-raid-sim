package tacticus

object Permutations {
  def generateTeamPermutations(
      characters: List[Int],
      abilities: List[Int]
  ): List[(List[Int], List[Boolean], Int)] = {
    val combinations = generateCombinations(characters)
    combinations.flatMap(combo => {
      val abilityCombinations = generateAbilityCombinations(abilities.size)
      abilityCombinations.map(ab => {
        val team = Team(combo.map(id => Config.character(id).get))
        val result = calculateTeam(team, ab)
        (combo, ab, result)
      })
    })
  }
  def generateAbilityPermutations(teams: List[Team]): List[(List[Int], List[Boolean], Int)] = {
    teams.flatMap(team => {
      val abilityCombinations = generateAbilityCombinations(team.characters.size)
      abilityCombinations.map(ab => {
//        val teamCopy = team.copy(abilities = ab)
//        val result = calculateTeam(teamCopy, ab)
        (team.characters.map(_.id), ab, 0)
      })
    })
  }
  def generateBattlePermutations(
      team: Team,
      abilities: List[Int],
      targets: List[Int],
      rounds: Int
  ): List[(Int, List[Int], Int)] = {
    targets.map(targetId => {
      val battle = Battle.simulate(team, abilities, rounds, targetId)
      (targetId, abilities, battle.totalDamage)
    })
  }
  private def generateCombinations(chars: List[Int]): List[List[Int]] = {
    def combine(chars: List[Int], prefix: List[Int], depth: Int): List[List[Int]] = {
      if (depth == 0) List(prefix)
      else chars.flatMap(c => combine(chars.filter(_ != c), prefix :+ c, depth - 1))
    }
    combine(chars, List.empty, 5)
  }
  private def generateAbilityCombinations(charCount: Int): List[List[Boolean]] = {
    (1 to (1 << charCount))
      .map(i => List.range(0, charCount).map(idx => ((i >> (charCount - 1 - idx)) & 1) == 1))
      .toList
  }
  private def calculateTeam(team: Team, abilityStates: List[Boolean]): Int = {
    val abilityIds = abilityStates.zipWithIndex.map { case (state, idx) =>
      if (state) idx + 1 else 0
    }
    val roundResult = TeamRound.calculate(team, abilityIds)
    roundResult.totalDamage
  }
  def writeTeamPermutationsToFile(
      filename: String,
      data: List[(List[Int], List[Boolean], Int)]
  ): Unit = {
    val writer = new java.io.PrintWriter(filename)
    writer.write("team_composition,ability_sequence,damage\n")
    data.foreach(row =>
      writer.write(s"${row._1.mkString(",")},${row._2.mkString(",")},${row._3}\n")
    )
    writer.close()
  }
  def writeBattlePermutationsToFile(filename: String, data: List[(Int, List[Int], Int)]): Unit = {
    val writer = new java.io.PrintWriter(filename)
    writer.write("target_id,ability_sequence,damage\n")
    data.foreach(row => writer.write(s"${row._1},${row._2.mkString(",")},${row._3}\n"))
    writer.close()
  }
}
