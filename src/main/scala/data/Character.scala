package tacticus
case class Character(
    id: Int,
    name: String,
    damage: Int,
    meleeHits: Int,
    rangeHits: Int,
    equipment: List[Equipment],
    abilities: List[Ability]
):
  lazy val isRanged: Boolean = rangeHits > 0
  lazy val isMelee: Boolean = !isRanged
  def getDamage(hit: Hit, context: Context): Int =
    abilities.foldLeft(0)((d, ability) =>
      d + ability.getDamage(this, hit, context)
    )
  def getCritChance(hit: Hit, context: Context): Double =
    abilities.foldLeft(0.0)((c, ability) =>
      c + ability.getCritChance(this, hit, context)
    )
  def getCritDamage(hit: Hit, context: Context): Int =
    abilities.foldLeft(0)((d, ability) =>
      d + ability.getCritDamage(this, hit, context)
    )
  def getBonusDamage(hit: Hit, context: Context): Int =
    abilities.foldLeft(0)((d, ability) =>
      d + ability.getBonusDamage(this, hit, context)
    )
  def getMultiplier(hit: Hit, context: Context): Double =
    abilities.foldLeft(1.0)((m, ability) =>
      m * ability.getMultiplier(this, hit, context)
    )
end Character
