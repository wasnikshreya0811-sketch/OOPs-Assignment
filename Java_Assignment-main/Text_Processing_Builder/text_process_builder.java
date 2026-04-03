class TextProcessingBuilder {
    public static void main(String[] args) {

        // Create StringBuilder object
        StringBuilder sb = new StringBuilder("Hello");

        // Append additional text
        sb.append(" Java");

        // Display modified string
        System.out.println("Modified String: " + sb);
    }
}

/*
Difference between StringBuilder and StringBuffer:

1. StringBuffer is synchronized (thread-safe).
2. StringBuilder is not synchronized (not thread-safe).
3. StringBuilder is faster than StringBuffer.
4. StringBuffer is used in multi-threaded environments.
5. StringBuilder is preferred in single-threaded applications.
*/