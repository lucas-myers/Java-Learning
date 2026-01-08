public class Photo {

    int width;
    int height;

    Photo(int width, int height) {
        this.width = width;
        this.height = height;
    }

    void compare(int length) {

        if (width < length || height < length) {
            System.out.println("UPLOAD ANOTHER");
        } else if (width == height) {
            System.out.println("ACCEPTED");
        } else {
            System.out.println("CROP IT");
        }
    }
}

