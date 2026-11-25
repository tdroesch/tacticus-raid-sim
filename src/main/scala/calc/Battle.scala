package tacticus

object Battle {
  def simulate(team: Team, abilities: List[Int], rounds: Int, targetId: Int): BattleResult = {
    val roundResults = (1 to rounds).map(_ => simulateRound(team, abilities, targetId))
    val totalDamage = roundResults.map(_.totalDamage).sum
    val averageDamage = totalDamage / rounds.toDouble
    BattleResult(
      targetId = targetId,
      rounds = roundResults.toList,
      totalDamage = totalDamage,
      averageDamagePerRound = averageDamage
    )
  }
  private def simulateRound(team: Team, abilities: List[Int], targetId: Int): RoundResult = {
    val characterIds = team.characters.map(_.id)
    val activeAbilities = abilities.map(_ => false)
    val roundResults =
      characterIds.map(charId => SingleAttack.apply(charId, team, abilities)).toList
    val totalDamage = roundResults.map(_.totalDamage).sum
    val allHits = roundResults.flatMap(_.hits)
    RoundResult(
      teamComposition = characterIds,
      abilitiesUsed = activeAbilities,
      totalDamage = totalDamage,
      roundResults = roundResults,
      hits = allHits
    )
  }
}
