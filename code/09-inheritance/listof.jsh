// @expect-error
List<String> names = List.of("Anni", "Paul", "Gunta");
names.add("Marcel")
List<String> mutable = new ArrayList<>(names);
mutable.add("Marcel")
mutable
