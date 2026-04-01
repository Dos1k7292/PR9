import java.util.*;

class RoomBookingSystem {
    private Set<Integer> availableRooms = new HashSet<>();
    private Map<Integer, String> bookedRooms = new HashMap<>();

    public RoomBookingSystem() {
        availableRooms.add(101);
        availableRooms.add(102);
        availableRooms.add(103);
        availableRooms.add(201);
        availableRooms.add(202);
    }

    public boolean checkAvailability(int roomNumber) {
        return availableRooms.contains(roomNumber);
    }

    public void bookRoom(int roomNumber, String guestName) {
        if (availableRooms.contains(roomNumber)) {
            availableRooms.remove(roomNumber);
            bookedRooms.put(roomNumber, guestName);
            System.out.println("Номер " + roomNumber + " забронирован для " + guestName);
        } else {
            System.out.println("Номер " + roomNumber + " недоступен");
        }
    }

    public void cancelBooking(int roomNumber) {
        if (bookedRooms.containsKey(roomNumber)) {
            String guestName = bookedRooms.remove(roomNumber);
            availableRooms.add(roomNumber);
            System.out.println("Бронирование номера " + roomNumber + " для " + guestName + " отменено");
        } else {
            System.out.println("Для номера " + roomNumber + " активного бронирования нет");
        }
    }
}

class RestaurantSystem {
    private Map<Integer, String> reservedTables = new HashMap<>();

    public void bookTable(String guestName, int tableNumber) {
        if (!reservedTables.containsKey(tableNumber)) {
            reservedTables.put(tableNumber, guestName);
            System.out.println("Стол " + tableNumber + " забронирован для " + guestName);
        } else {
            System.out.println("Стол " + tableNumber + " уже занят");
        }
    }

    public void orderFood(String guestName, List<String> dishes) {
        System.out.println("Заказ еды для " + guestName + ": " + String.join(", ", dishes));
    }

    public void cancelTableBooking(int tableNumber) {
        if (reservedTables.containsKey(tableNumber)) {
            String guestName = reservedTables.remove(tableNumber);
            System.out.println("Бронь стола " + tableNumber + " для " + guestName + " отменена");
        } else {
            System.out.println("Бронь стола " + tableNumber + " не найдена");
        }
    }
}

class EventManagementSystem {
    private Map<String, Integer> events = new HashMap<>();

    public void bookConferenceHall(String eventName, int hallNumber) {
        events.put(eventName, hallNumber);
        System.out.println("Конференц-зал " + hallNumber + " забронирован для мероприятия: " + eventName);
    }

    public void orderEquipment(String eventName, List<String> equipment) {
        System.out.println("Оборудование для мероприятия \"" + eventName + "\": " + String.join(", ", equipment));
    }

    public void cancelEvent(String eventName) {
        if (events.containsKey(eventName)) {
            events.remove(eventName);
            System.out.println("Мероприятие \"" + eventName + "\" отменено");
        } else {
            System.out.println("Мероприятие \"" + eventName + "\" не найдено");
        }
    }
}

class CleaningService {
    public void scheduleCleaning(int roomNumber, String time) {
        System.out.println("Уборка номера " + roomNumber + " запланирована на " + time);
    }

    public void performCleaning(int roomNumber) {
        System.out.println("Уборка номера " + roomNumber + " выполнена");
    }

    public void requestUrgentCleaning(int roomNumber) {
        System.out.println("Срочная уборка запрошена для номера " + roomNumber);
    }
}

class TaxiService {
    public void callTaxi(String guestName, String destination) {
        System.out.println("Такси вызвано для " + guestName + " до: " + destination);
    }
}

class HotelFacade {
    private RoomBookingSystem roomBookingSystem;
    private RestaurantSystem restaurantSystem;
    private EventManagementSystem eventManagementSystem;
    private CleaningService cleaningService;
    private TaxiService taxiService;

    public HotelFacade() {
        roomBookingSystem = new RoomBookingSystem();
        restaurantSystem = new RestaurantSystem();
        eventManagementSystem = new EventManagementSystem();
        cleaningService = new CleaningService();
        taxiService = new TaxiService();
    }

    public void bookRoomWithServices(int roomNumber, String guestName, List<String> dishes, String cleaningTime) {
        System.out.println("\n=== БРОНИРОВАНИЕ НОМЕРА С УСЛУГАМИ ===");
        if (roomBookingSystem.checkAvailability(roomNumber)) {
            roomBookingSystem.bookRoom(roomNumber, guestName);

            if (dishes != null && !dishes.isEmpty()) {
                restaurantSystem.orderFood(guestName, dishes);
            }

            if (cleaningTime != null && !cleaningTime.isEmpty()) {
                cleaningService.scheduleCleaning(roomNumber, cleaningTime);
            }
        } else {
            System.out.println("Невозможно выполнить бронирование. Номер занят.");
        }
    }

    public void organizeEvent(String eventName, int hallNumber, List<String> equipment, List<Integer> rooms, List<String> guests) {
        System.out.println("\n=== ОРГАНИЗАЦИЯ МЕРОПРИЯТИЯ ===");
        eventManagementSystem.bookConferenceHall(eventName, hallNumber);

        if (equipment != null && !equipment.isEmpty()) {
            eventManagementSystem.orderEquipment(eventName, equipment);
        }

        if (rooms != null && guests != null) {
            int count = Math.min(rooms.size(), guests.size());
            for (int i = 0; i < count; i++) {
                int roomNumber = rooms.get(i);
                String guestName = guests.get(i);

                if (roomBookingSystem.checkAvailability(roomNumber)) {
                    roomBookingSystem.bookRoom(roomNumber, guestName);
                } else {
                    System.out.println("Номер " + roomNumber + " недоступен для участника " + guestName);
                }
            }
        }
    }

    public void reserveRestaurantTableWithTaxi(String guestName, int tableNumber, String destination) {
        System.out.println("\n=== БРОНИРОВАНИЕ СТОЛА С ВЫЗОВОМ ТАКСИ ===");
        restaurantSystem.bookTable(guestName, tableNumber);
        taxiService.callTaxi(guestName, destination);
    }

    public void cancelRoomBooking(int roomNumber) {
        System.out.println("\n=== ОТМЕНА БРОНИРОВАНИЯ НОМЕРА ===");
        roomBookingSystem.cancelBooking(roomNumber);
    }

    public void cancelRestaurantTable(int tableNumber) {
        System.out.println("\n=== ОТМЕНА БРОНИ СТОЛА ===");
        restaurantSystem.cancelTableBooking(tableNumber);
    }

    public void cancelEventBooking(String eventName) {
        System.out.println("\n=== ОТМЕНА МЕРОПРИЯТИЯ ===");
        eventManagementSystem.cancelEvent(eventName);
    }

    public void requestCleaningNow(int roomNumber) {
        System.out.println("\n=== СРОЧНАЯ УБОРКА ===");
        cleaningService.requestUrgentCleaning(roomNumber);
    }

    public void performRoomCleaning(int roomNumber) {
        System.out.println("\n=== ВЫПОЛНЕНИЕ УБОРКИ ===");
        cleaningService.performCleaning(roomNumber);
    }
}

abstract class OrganizationComponent {
    protected String name;

    public OrganizationComponent(String name) {
        this.name = name;
    }

    public void add(OrganizationComponent component) {
        throw new UnsupportedOperationException();
    }

    public void remove(OrganizationComponent component) {
        throw new UnsupportedOperationException();
    }

    public abstract void display(int depth);
    public abstract double getBudget();
    public abstract int getEmployeeCount();
    public abstract Employee findEmployeeByName(String name);
    public abstract List<Employee> getAllEmployees();
}

class Employee extends OrganizationComponent {
    private String position;
    protected double salary;

    public Employee(String name, String position, double salary) {
        super(name);
        this.position = position;
        this.salary = salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getPosition() {
        return position;
    }

    @Override
    public void display(int depth) {
        System.out.println(" ".repeat(depth) + "- Сотрудник: " + name + ", должность: " + position + ", зарплата: " + salary);
    }

    @Override
    public double getBudget() {
        return salary;
    }

    @Override
    public int getEmployeeCount() {
        return 1;
    }

    @Override
    public Employee findEmployeeByName(String name) {
        if (this.name.equalsIgnoreCase(name)) {
            return this;
        }
        return null;
    }

    @Override
    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        employees.add(this);
        return employees;
    }

    @Override
    public String toString() {
        return "Employee{name='" + name + "', position='" + position + "', salary=" + salary + "}";
    }
}

class Contractor extends Employee {
    private double fixedPayment;

    public Contractor(String name, String position, double fixedPayment) {
        super(name, position, 0);
        this.fixedPayment = fixedPayment;
    }

    @Override
    public double getBudget() {
        return 0;
    }

    @Override
    public void display(int depth) {
        System.out.println(" ".repeat(depth) + "- Контрактор: " + name + ", должность: " + getPosition() + ", фикс. оплата: " + fixedPayment);
    }

    @Override
    public String toString() {
        return "Contractor{name='" + name + "', position='" + getPosition() + "', fixedPayment=" + fixedPayment + "}";
    }
}

class Department extends OrganizationComponent {
    private List<OrganizationComponent> children = new ArrayList<>();

    public Department(String name) {
        super(name);
    }

    @Override
    public void add(OrganizationComponent component) {
        children.add(component);
    }

    @Override
    public void remove(OrganizationComponent component) {
        children.remove(component);
    }

    @Override
    public void display(int depth) {
        System.out.println(" ".repeat(depth) + "+ Отдел: " + name);
        for (OrganizationComponent component : children) {
            component.display(depth + 4);
        }
    }

    @Override
    public double getBudget() {
        double total = 0;
        for (OrganizationComponent component : children) {
            total += component.getBudget();
        }
        return total;
    }

    @Override
    public int getEmployeeCount() {
        int count = 0;
        for (OrganizationComponent component : children) {
            count += component.getEmployeeCount();
        }
        return count;
    }

    @Override
    public Employee findEmployeeByName(String name) {
        for (OrganizationComponent component : children) {
            Employee found = component.findEmployeeByName(name);
            if (found != null) {
                return found;
            }
        }
        return null;
    }

    @Override
    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        for (OrganizationComponent component : children) {
            employees.addAll(component.getAllEmployees());
        }
        return employees;
    }

    public void showAllEmployeesList() {
        System.out.println("\nСписок сотрудников отдела \"" + name + "\" и его подотделов:");
        for (Employee employee : getAllEmployees()) {
            System.out.println(employee);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("МОДУЛЬ 09. СТРУКТУРНЫЕ ПАТТЕРНЫ: FACADE И COMPOSITE");
        System.out.println("==================================================");

        System.out.println("\n\n############### FACADE ###############");

        HotelFacade hotelFacade = new HotelFacade();

        hotelFacade.bookRoomWithServices(
                101,
                "Dosymzhan",
                Arrays.asList("Пицца", "Чай", "Салат"),
                "18:00"
        );

        hotelFacade.organizeEvent(
                "IT Conference",
                1,
                Arrays.asList("Проектор", "Микрофоны", "Колонки"),
                Arrays.asList(102, 103),
                Arrays.asList("Aidos", "Nursultan")
        );

        hotelFacade.reserveRestaurantTableWithTaxi(
                "Aliya",
                5,
                "Аэропорт"
        );

        hotelFacade.requestCleaningNow(101);
        hotelFacade.performRoomCleaning(101);
        hotelFacade.cancelRestaurantTable(5);
        hotelFacade.cancelEventBooking("IT Conference");
        hotelFacade.cancelRoomBooking(101);

        System.out.println("\n\n############### COMPOSITE ###############");

        Department company = new Department("Tech Company");

        Department itDepartment = new Department("IT Department");
        Department hrDepartment = new Department("HR Department");
        Department devTeam = new Department("Development Team");
        Department qaTeam = new Department("QA Team");

        Employee emp1 = new Employee("Dosymzhan", "Java Developer", 350000);
        Employee emp2 = new Employee("Aidos", "Backend Developer", 400000);
        Employee emp3 = new Employee("Aliya", "HR Manager", 300000);
        Employee emp4 = new Employee("Nursultan", "QA Engineer", 280000);
        Contractor contractor1 = new Contractor("Miras", "UI Consultant", 200000);

        devTeam.add(emp1);
        devTeam.add(emp2);
        devTeam.add(contractor1);

        qaTeam.add(emp4);

        itDepartment.add(devTeam);
        itDepartment.add(qaTeam);

        hrDepartment.add(emp3);

        company.add(itDepartment);
        company.add(hrDepartment);

        System.out.println("\n=== ИЕРАРХИЯ ОРГАНИЗАЦИИ ===");
        company.display(0);

        System.out.println("\n=== РАСЧЕТ БЮДЖЕТА ===");
        System.out.println("Общий бюджет компании: " + company.getBudget());
        System.out.println("Бюджет IT отдела: " + itDepartment.getBudget());
        System.out.println("Бюджет HR отдела: " + hrDepartment.getBudget());

        System.out.println("\n=== КОЛИЧЕСТВО СОТРУДНИКОВ ===");
        System.out.println("Всего сотрудников в компании: " + company.getEmployeeCount());
        System.out.println("Сотрудников в IT отделе: " + itDepartment.getEmployeeCount());
        System.out.println("Сотрудников в HR отделе: " + hrDepartment.getEmployeeCount());

        System.out.println("\n=== ПОИСК СОТРУДНИКА ===");
        Employee found = company.findEmployeeByName("Aidos");
        if (found != null) {
            System.out.println("Найден сотрудник: " + found);
        } else {
            System.out.println("Сотрудник не найден");
        }

        System.out.println("\n=== ИЗМЕНЕНИЕ ЗАРПЛАТЫ И ПЕРЕСЧЕТ БЮДЖЕТА ===");
        emp1.setSalary(450000);
        System.out.println("Новый бюджет компании: " + company.getBudget());
        System.out.println("Новый бюджет IT отдела: " + itDepartment.getBudget());

        itDepartment.showAllEmployeesList();
    }
}
