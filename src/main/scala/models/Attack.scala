package tacticus
case class Attack(targetId: Int, damageType: String, hits: List[Hit])
// Attack generates hits one at a time.  Each hit is generated with a base damage and piercing ratio.
