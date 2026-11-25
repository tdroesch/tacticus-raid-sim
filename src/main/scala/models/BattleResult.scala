package tacticus
case class BattleResult(targetId: Int, rounds: List[RoundResult], totalDamage: Int, averageDamagePerRound: Double)
