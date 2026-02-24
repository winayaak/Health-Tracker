package ht;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

	private static class Habit {
		private final String name;
		private int streak; // number of days marked as done
		private LocalDate lastDoneDate; // last calendar day this habit was done

		Habit(String name) {
			this.name = name;
			this.streak = 0;
			this.lastDoneDate = null;
		}

		void markDoneToday() {
			LocalDate today = LocalDate.now();
			if (!today.equals(lastDoneDate)) {
				streak++;
				lastDoneDate = today;
			}
		}

		boolean isDoneToday() {
			LocalDate today = LocalDate.now();
			return today.equals(lastDoneDate);
		}

		@Override
		public String toString() {
			String status = isDoneToday() ? "DONE today" : "NOT done today";
			return name + " | streak: " + streak + " | " + status;
		}
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		List<Habit> habits = new ArrayList<>();

		System.out.println("=== Simple Habit Tracker ===");

		boolean running = true;
		while (running) {
			System.out.println();
			System.out.println("Choose an option:");
			System.out.println("1) Add habit");
			System.out.println("2) List habits");
			System.out.println("3) Mark habit as done for today");
			System.out.println("4) Reset today's status for all habits");
			System.out.println("0) Exit");
			System.out.print("Your choice: ");

			String choice = scanner.nextLine().trim();

			switch (choice) {
			case "1":
				System.out.print("Enter habit name: ");
				String name = scanner.nextLine().trim();
				if (!name.isEmpty()) {
					habits.add(new Habit(name));
					System.out.println("Added habit: " + name);
				} else {
					System.out.println("Habit name cannot be empty.");
				}
				break;

			case "2":
				if (habits.isEmpty()) {
					System.out.println("No habits yet. Add one first.");
				} else {
					System.out.println("Your habits:");
					for (int i = 0; i < habits.size(); i++) {
						System.out.println((i + 1) + ") " + habits.get(i));
					}
				}
				break;

			case "3":
				if (habits.isEmpty()) {
					System.out.println("No habits to mark. Add one first.");
					break;
				}
				System.out.println("Which habit did you complete today?");
				for (int i = 0; i < habits.size(); i++) {
					System.out.println((i + 1) + ") " + habits.get(i));
				}
				System.out.print("Enter number: ");
				String indexInput = scanner.nextLine().trim();
				try {
					int index = Integer.parseInt(indexInput) - 1;
					if (index < 0 || index >= habits.size()) {
						System.out.println("Invalid number.");
					} else {
						Habit habit = habits.get(index);
						habit.markDoneToday();
						System.out.println("Marked as done for today: " + habit.name);
					}
				} catch (NumberFormatException e) {
					System.out.println("Please enter a valid number.");
				}
				break;

			case "4":
				if (habits.isEmpty()) {
					System.out.println("No habits to reset.");
					break;
				}
				LocalDate today = LocalDate.now();
				for (Habit h : habits) {
					if (h.isDoneToday()) {
						h.lastDoneDate = today.minusDays(1);
					}
				}
				System.out.println("Today's status reset. You can mark them again.");
				break;

			case "0":
				running = false;
				System.out.println("Goodbye!");
				break;

			default:
				System.out.println("Unknown option, please choose 0–4.");
			}
		}

		scanner.close();
	}
}
