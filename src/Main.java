static Scanner input = new Scanner(System.in);
void main() {
    promptInt();

    promptDouble();

    promptString();

}


static void promptInt () {

    while (true) {
        try {
            System.out.println("Enter an Integer");
            int num1 = Integer.parseInt(input.nextLine());
            break;
        } catch (Exception e) {
            System.out.println("Invalid, try again");
        }
    }
}



static void promptDouble () {
    while (true) {
        try {
            System.out.println("Enter a double");
            double num1 = Double.parseDouble(input.nextLine());
            break;
        } catch (Exception e) {
            System.out.println("Invalid, try again");
        }
    }
}




static void promptString() {
    boolean isTrueInteger = false;
    boolean isTrueDouble = false;
    System.out.println("Enter a String");
    String val = input.nextLine();
    //below checks if integer. Thats it.
    while (true) {
            try {
                Integer.parseInt(val);
                isTrueInteger = true;
                break;
            } catch (Exception e) {
                isTrueInteger = false;
                break;
            }
    }

    //below checks if double. Thats it.

    while (true) {
        while (true) {
            try {
                Double.parseDouble(val);
                isTrueDouble = true;
                break;
            } catch (Exception e) {
                isTrueDouble = false;
                break;
            }
        }

        if (!isTrueInteger && !isTrueDouble) {
            System.out.println("This is a string");
            break;
        } else {
            System.out.println("This isn't a string");
            System.out.println("Enter a String");
            val = input.nextLine();
        }
    }


}



