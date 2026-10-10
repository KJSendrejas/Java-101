package dem;

import java.io.*;
import java.util.*;

public class FileHandler {
	private static File file = new File("water_deliveries.txt");

	public static void creatFile() {
		try {
			file.createNewFile();
		} catch (Exception ex) {
			System.out.println("Error" + ex);
		}
	}

	public static void readFile(ArrayList<Delivery> deliveries) {
		Scanner fileReader = null;
		try {
			fileReader = new Scanner(file);
			while (fileReader.hasNextLine()) {
				String line = fileReader.nextLine().trim();
				if (line.isEmpty()) {
					continue;
				}
				Scanner lineScanner = new Scanner(line);
				lineScanner.useDelimiter(";");
				String DeliveryID = lineScanner.next();
				String CustomerName = lineScanner.next();
				String WaterType = lineScanner.next();
				int NumGal = lineScanner.nextInt();
				double PricePer = lineScanner.nextDouble();
				lineScanner.close();

				Delivery delivery = new Delivery(DeliveryID, CustomerName, WaterType, NumGal, PricePer);
				deliveries.add(delivery);

			}
		} catch (Exception ex) {
			System.out.println("Error" + ex);
		} finally {
			if (fileReader != null) {
				fileReader.close();
			}
		}

	}

	public static void writeFile(ArrayList<Delivery> deliveries) {
		PrintWriter fileWriter = null;
		try {
			fileWriter = new PrintWriter(file);
			for (Delivery delivery : deliveries) {
				String line = delivery.getDeliveryID() + ";" + delivery.getCustomerName() + ";"
						+ delivery.getWaterType() + ";" + delivery.getNumGal() + ";" + delivery.getPricePer();
				fileWriter.println(line);
			}
		} catch (Exception ex) {
			System.out.println("Error" + ex);
		} finally {
			if (fileWriter != null) {
				fileWriter.close();
			}
		}

	}
}
