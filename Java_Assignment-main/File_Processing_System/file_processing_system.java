class FileProcessingSystem {
    public static void main(String[] args) {

        try {
            // Simulating file reading
            System.out.println("Reading file...");

            // Simulated exception (optional)
            int a = 10 / 2;

        } catch (Exception e) {
            System.out.println("Error while reading file");
        } finally {
            // Cleanup code
            System.out.println("Closing file resources");
        }
    }
}