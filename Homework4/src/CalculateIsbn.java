class CalculateIsbn {

    public String isbn(String isbnStr) {
        int sum = 0;

        for (int i = 0; i < 9; i++) {
            int digit = isbnStr.charAt(i) - '0';
            sum += digit * (i + 1);
        }

        int checksum = sum % 11;

        if (checksum == 10) {
            return isbnStr + "X";
        } else {
            return isbnStr + checksum;
        }
    }
}
