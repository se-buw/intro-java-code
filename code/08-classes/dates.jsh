import java.time.*
LocalDate opening = LocalDate.of(1923, 8, 15)
opening.getDayOfWeek()
LocalDate.of(2025, 11, 28).getDayOfWeek()
LocalDate start = LocalDate.of(2026, 10, 12)
start.plusWeeks(15)
Period.between(opening, start)
start.isLeapYear()
