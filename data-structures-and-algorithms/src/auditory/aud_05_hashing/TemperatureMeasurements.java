package auditory.aud_05_hashing;

import implementations.Hash.OBHT;

import java.util.Scanner;

public class TemperatureMeasurements {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.nextLine();

        OBHT<CustomMapKey, Measurement> map = new OBHT<>(n);

        for (int i = 0; i < n; i++) {
            String line = scanner.nextLine();
            String[] parts = line.split(" ");

            String city = parts[0].split(",")[0];
            String country = parts[0].split(",")[1];

            String startTime = parts[1];
            String endTime = parts[2];
            double temperature = Double.parseDouble(parts[3]);

            Measurement measurement = new Measurement(city, country, startTime, endTime, temperature);
            CustomMapKey key = new CustomMapKey(country, city);

            int bucketNum = map.search(key);

            if (bucketNum == -1) {
                map.insert(key, measurement);
            } else {
                Measurement existingMeasurement = map.getBucket(bucketNum).value;

                if (measurement.temperature > existingMeasurement.temperature) {
                    map.insert(key, measurement);
                }
            }
        }
        String line = scanner.nextLine();
        String city = line.split(",")[0].trim();
        String country = line.split(",")[1].trim();

        CustomMapKey key = new CustomMapKey(country, city);

        int bucketNum = map.search(key);

        if (bucketNum == -1) {
            System.out.println("No data");
        } else {
            Measurement measurement = map.getBucket(bucketNum).value;
            System.out.println(measurement);
        }
    }

    static class Measurement {
        String City;
        String Country;
        String startTime;
        String endTime;
        double temperature;

        public Measurement(String city, String country, String startTime, String endTime, double temperature) {
            City = city;
            Country = country;
            this.startTime = startTime;
            this.endTime = endTime;
            this.temperature = temperature;
        }

        @Override
        public String toString() {
            return City + " " + Country + " " + startTime + " " + endTime + " " + temperature;
        }
    }

    static class CustomMapKey implements Comparable<CustomMapKey> {
        String country;
        String city;

        public CustomMapKey(String country, String city) {
            this.country = country;
            this.city = city;
        }

        @Override
        public int compareTo(CustomMapKey o) {
            int countryComparison = this.country.compareTo(o.country);
            if (countryComparison != 0) {
                return countryComparison;
            }
            return this.city.compareTo(o.city);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }

            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }

            CustomMapKey other = (CustomMapKey) obj;
            return this.compareTo(other) == 0;
        }

        @Override
        public String toString() {
            return country + "," + city;
        }

        @Override
        public int hashCode() {
            return country.hashCode() * 31 + city.hashCode();
        }
    }
}
