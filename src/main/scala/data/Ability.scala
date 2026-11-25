package tacticus
abstract case class Ability(id: Int, name: String, cooldown: Int):
//  def getHits(context: Context): Int = 0
  def getDamage(character: Character, hit: Hit, context: Context): Int = 0
  def getCritChance(character: Character, hit: Hit, context: Context): Double = 0.0
  def getCritDamage(character: Character, hit: Hit, context: Context): Int = 0
  def getBonusDamage(character: Character, hit: Hit, context: Context): Int = 0
  def getMultiplier(character: Character, hit: Hit, context: Context): Double = 1.0
