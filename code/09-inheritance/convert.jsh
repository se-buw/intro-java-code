List<String> names = new ArrayList<>(List.of("Anni", "Marcel", "Gunta"));
String[] array = names.toArray(String[]::new);
array.length
List<String> fixed = Arrays.asList(array);
fixed.reversed()
