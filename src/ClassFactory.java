public class ClassFactory {

    public CharacterClass getClass(String classType) {
        if (classType == null || classType.isEmpty()) {
            return null;
        }

        if ("PALADIN".equalsIgnoreCase(classType)) {
            return new Paladin();
        } else if ("ROGUE".equalsIgnoreCase(classType)) {
            return new Rogue();
        }

        return null;
    }
}
