package tacticus
case class Team(characters: List[Character]):
  def getDamage(hit: Hit, context: Context): Int =
    characters.map(_.getDamage(hit, context)).sum
  def getCrit(hit: Hit, context: Context): Int =
    math.round(getCritChance(hit, context) * getCritDamage(hit, context)).toInt
  def getCritChance(hit: Hit, context: Context): Double =
    characters.map(_.getCritChance(hit, context)).sum
  def getCritDamage(hit: Hit, context: Context): Int =
    characters.map(_.getCritDamage(hit, context)).sum
  def getBonusDamage(hit: Hit, context: Context): Int =
    characters.map(_.getBonusDamage(hit, context)).sum
  def getMultipliers(hit: Hit, context: Context): Double =
    characters.map(_.getMultiplier(hit, context)).product
end Team
