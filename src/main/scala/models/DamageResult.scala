package tacticus
case class DamageResult(characterId: Int, totalDamage: Int, hits: List[Hit], attackUsed: Option[Attack])
