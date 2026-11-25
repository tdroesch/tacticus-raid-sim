package tacticus
case class Hit(attack: Attack, pierceRatio: Double, hitNumber: Int):
  def damage(context: Context): Int =
    // Base damage +
    // Crit damage +
    // Bonuse damage +
    // Greater or [damage - armor | damage * pierce ratio] *
    // multipliers *
    val damage: Int = baseDamage(context) +
      critDamage(context) +
      bonusDamage(context)
    math
      .round(
        ((damage - context.target.armor) max (math
          .round(damage * pierceRatio)
          .toInt)) * multipliers(context)
      )
      .toInt

  private def baseDamage(context: Context): Int =
    context.team.getDamage(this, context)
  private def critDamage(context: Context): Int =
    context.team.getCritDamage(this, context)
  private def bonusDamage(context: Context): Int =
    context.team.getBonusDamage(this, context)
  private def multipliers(context: Context): Double =
    context.team.getMultipliers(this, context)
end Hit
