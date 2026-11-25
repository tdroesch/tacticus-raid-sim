package tacticus
case class Context(
  // Define your context properties and methods here
  target: Target = null,
  team: Team = null,
  currentAbility: Ability = null,
  currentTurn: Int = 0,
  abilityUsageMap: Map[Int, List[Ability]] = Map(),
  parameters: Map[String, Any] = Map()
)
