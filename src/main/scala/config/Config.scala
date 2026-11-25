package tacticus
import scala.io.Source

object Config {
  private var characters: Set[Character] = Set.empty
  private var abilities: Set[Ability] = Set.empty
  def character(id: Int): Option[Character] = characters.find(_.id == id)
  def ability(id: Int): Option[Ability] = abilities.find(_.id == id)
  case class TeamFromCSV(characterIds: List[Int], abilities: List[Boolean])
  def loadCharactersFromCsv(filePath: String): List[Character] = {
    val lines = Source.fromFile(filePath).getLines().toList
    lines.tail.map(parseCharacter).distinct
  }
  private def parseCharacter(line: String): Character = {
    val parts = line.split(",")
    val charId = parts(0).toInt
    val name = parts(1)
    val damage = parts(2).toInt
    val meleeHits = parts(3).toInt
    val rangeHits = parts(4).toInt
    val equipment = List.empty[Equipment]
    val abilities = List.empty[Ability]
    Character(charId, name, damage, meleeHits, rangeHits, equipment, abilities)
  }
  def loadTeamFromCsv(filePath: String): List[TeamFromCSV] = {
    val lines = Source.fromFile(filePath).getLines().toList
    lines.take(5).map(parseTeam).distinct
  }
  private def parseTeam(line: String): TeamFromCSV = {
    val parts = line.split(",")
    val ids = List(1, 2, 3, 4, 5).map(_.toInt)
    val abilities = List.fill(5)(false)
    TeamFromCSV(ids, abilities)
  }
  def parseAbilitiesString(str: String): List[Int] = {
    if (str.isEmpty) List.empty[Int]
    else str.split(",").toList.map(_.toInt).filter(_ > 0)
  }
}
