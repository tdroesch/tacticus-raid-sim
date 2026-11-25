package tacticus

object SingleAttack {
  def apply(charId: Int, team: Team, abilities: List[Int]): DamageResult = {
    val character = team.characters.find(_.id == charId).getOrElse(team.characters.head)
    val activeAbilities = filterActiveAbilities(character.abilities, abilities)
    // create a context for the attack include
    //   - target
    //   - active abilities
    //   - attacker
    //   - set round to N/A
    DamageResult(
      characterId = charId,
      totalDamage = 0,
      hits = List.empty[Hit],
      attackUsed = None
    )
  }
  private def filterActiveAbilities(
      abilities: List[Ability],
      activeIds: List[Int]
  ): List[Ability] = {
    abilities.filter(a => activeIds.contains(a.id))
  }
}
