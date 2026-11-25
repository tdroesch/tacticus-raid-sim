package tacticus

object TeamRound {
  def calculate(team: Team, abilities: List[Int]): RoundResult = {
    val roundResults =
      team.characters.map(charId => SingleAttack.apply(charId.id, team, abilities)).toList
    val totalDamage = roundResults.map(_.totalDamage).sum
    val allHits = roundResults.flatMap(_.hits)
    val activeAbilities = abilities.map(_ => false)
    RoundResult(
      teamComposition = team.characters.map(_.id),
      abilitiesUsed = activeAbilities,
      totalDamage = totalDamage,
      roundResults = roundResults,
      hits = allHits
    )
  }
}
