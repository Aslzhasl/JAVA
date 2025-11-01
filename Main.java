import java.util.*;

class Flight {
    private String flightNumber;
    private String departureCity;
    private String arrivalCity;

    public Flight(String flightNumber, String departureCity, String arrivalCity) {
        this.flightNumber = flightNumber;
        this.departureCity = departureCity;
        this.arrivalCity = arrivalCity;
    }

    public String getFlightNumber() { return flightNumber; }
    public String getDepartureCity() { return departureCity; }
    public String getArrivalCity() { return arrivalCity; }

    @Override
    public String toString() {
        return flightNumber + " (" + departureCity + " → " + arrivalCity + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Flight)) return false;
        Flight f = (Flight) o;
        return Objects.equals(flightNumber, f.flightNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(flightNumber);
    }
}

class Passenger {
    private String name;

    public Passenger(String name) {
        this.name = name;
    }

    public String getName() { return name; }
}

class Ticket {
    private Passenger passenger;
    private int seatNumber;

    public Ticket(Passenger passenger, int seatNumber) {
        this.passenger = passenger;
        this.seatNumber = seatNumber;
    }

    public Passenger getPassenger() { return passenger; }
    public int getSeatNumber() { return seatNumber; }

    @Override
    public String toString() {
        return "Seat " + seatNumber + " - " + passenger.getName();
    }
}

public class Main {
    private static Map<Flight, List<Ticket>> bookings = new HashMap<>();

    public static void main(String[] args) {
        // Создаем заранее несколько рейсов
        Flight f1 = new Flight("KZ101", "Astana", "Almaty");
        Flight f2 = new Flight("KZ202", "Astana", "Dubai");
        Flight f3 = new Flight("KZ303", "Almaty", "London");

        bookings.put(f1, new ArrayList<>());
        bookings.put(f2, new ArrayList<>());
        bookings.put(f3, new ArrayList<>());

        Scanner sc = new Scanner(System.in);
        System.out.print("Введите город вылета: ");
        String city = sc.nextLine();

        // Поиск рейсов по городу
        List<Flight> foundFlights = new ArrayList<>();
        for (Flight f : bookings.keySet()) {
            if (f.getDepartureCity().equalsIgnoreCase(city)) {
                foundFlights.add(f);
            }
        }

        if (foundFlights.isEmpty()) {
            System.out.println("Рейсов из " + city + " не найдено.");
            return;
        }

        System.out.println("Найденные рейсы:");
        for (int i = 0; i < foundFlights.size(); i++) {
            System.out.println((i + 1) + ". " + foundFlights.get(i));
        }

        System.out.print("Выберите номер рейса: ");
        int choice = sc.nextInt();
        sc.nextLine(); // очистка буфера

        Flight selected = foundFlights.get(choice - 1);

        System.out.print("Введите имя пассажира: ");
        String name = sc.nextLine();

        System.out.print("Введите номер места: ");
        int seat = sc.nextInt();

        try {
            bookSeat(selected, new Passenger(name), seat);
            System.out.println("Бронирование успешно!");
        } catch (RuntimeException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println("\nСписок бронирований для " + selected + ":");
        for (Ticket t : bookings.get(selected)) {
            System.out.println("  " + t);
        }
    }

    private static void bookSeat(Flight flight, Passenger passenger, int seatNumber) {
        List<Ticket> tickets = bookings.get(flight);
        for (Ticket t : tickets) {
            if (t.getSeatNumber() == seatNumber) {
                throw new RuntimeException("Место №" + seatNumber + " уже забронировано!");
            }
        }
        tickets.add(new Ticket(passenger, seatNumber));
    }
}
