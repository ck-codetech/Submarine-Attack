import java.util.Scanner;

public class SubmarineAttack {

    public static boolean circleLegal(int xPos, int yPos, int radius) {
        if (xPos >= radius && xPos <= (300 - radius) && yPos >= radius && yPos <= (300 - radius)) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean directHit(int xPos, int yPos, int subX, int subY, int subWidth, int subHeight) {
        int closestX = xPos;
        if (xPos < subX) {
            closestX = subX;
        } else if (xPos > subX + subWidth) {
            closestX = subX + subWidth;
        }

        int closestY = yPos;
        if (yPos < subY) {
            closestY = subY;
        } else if (yPos > subY + subHeight) {
            closestY = subY + subHeight;
        }

        int diffX = xPos - closestX;
        int diffY = yPos - closestY;
        double distance = Math.sqrt((diffX * diffX) + (diffY * diffY));

        if (distance <= 30.0) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean indirectHit(int xPos, int yPos, int subX, int subY, int subWidth, int subHeight) {
        int closestX = xPos;
        if (xPos < subX) {
            closestX = subX;
        } else if (xPos > subX + subWidth) {
            closestX = subX + subWidth;
        }

        int closestY = yPos;
        if (yPos < subY) {
            closestY = subY;
        } else if (yPos > subY + subHeight) {
            closestY = subY + subHeight;
        }

        int diffX = xPos - closestX;
        int diffY = yPos - closestY;
        double distance = Math.sqrt((diffX * diffX) + (diffY * diffY));

        if (distance <= 50.0) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int blastRadius = 30;

        while (true) {
            System.out.println("Submarine has been spotted!\n");

            int subHeight = (int) (Math.random() * 11) + 10;
            int subWidth = (int) (Math.random() * 31) + 40;

            int subX = (int) (Math.random() * (300 - subWidth + 1));
            int subY = (int) (Math.random() * (300 - subHeight + 1));

            int depthChargesLeft = 5;
            boolean subDamaged = false;
            boolean subDestroyed = false;

            while (depthChargesLeft > 0 && subDestroyed == false) {

                System.out.print("Enter the x position of the depth charge: ");
                String sxPos = scan.nextLine();
                while (sxPos.equals("")) {
                    sxPos = scan.nextLine();
                }
                int xPos = Integer.parseInt(sxPos);

                while (xPos < 30 || xPos > 270) {
                    if ((xPos < 30 && xPos >= 0) || (xPos <= 300 && xPos > 270)) {
                        System.out.println("\tError! The depth charge must explode within the spotted area!");
                    } else {
                        System.out.println("\tError! The submarine is within this 300x300 meter area!");
                    }
                    System.out.print("Re-enter the x position of the depth charge: ");
                    sxPos = scan.nextLine();
                    while (sxPos.equals("")) {
                        sxPos = scan.nextLine();
                    }
                    xPos = Integer.parseInt(sxPos);
                }

                System.out.print("Enter the y position of the depth charge: ");
                String syPos = scan.nextLine();
                while (syPos.equals("")) {
                    syPos = scan.nextLine();
                }
                int yPos = Integer.parseInt(syPos);

                while (yPos < 30 || yPos > 270) {
                    if ((yPos < 30 && yPos >= 0) || (yPos <= 300 && yPos > 270)) {
                        System.out.println("\tError! The depth charge must explode within the spotted area!");
                    } else {
                        System.out.println("\tError! The submarine is within this 300x300 meter area!");
                    }
                    System.out.print("Re-enter the y position of the depth charge: ");
                    syPos = scan.nextLine();
                    while (syPos.equals("")) {
                        syPos = scan.nextLine();
                    }
                    yPos = Integer.parseInt(syPos);
                }

                depthChargesLeft--;

                if (directHit(xPos, yPos, subX, subY, subWidth, subHeight)) {
                    System.out.println("\n** Direct Hit! **");
                    System.out.println("The submarine has been destroyed!\n");
                    subDestroyed = true;
                } else if (indirectHit(xPos, yPos, subX, subY, subWidth, subHeight)) {
                    if (subDamaged == true) {
                        System.out.println("\n** Near Miss! **");
                        System.out.println("The submarine has been destroyed!\n");
                        subDestroyed = true;
                    } else {
                        System.out.println("\n** Intelligence shows the submarine has taken damage. **\n");
                        subDamaged = true;
                    }
                } else {
                    if (subDamaged == true) {
                        System.out.println("\n** Intelligence shows the submarine is still damaged, but survived this attack. **\n");
                    } else {
                        System.out.println("\n** Intelligence shows the submarine has not taken damage. **\n");
                    }
                }
            }

            if (subDestroyed == false) {
                System.out.println("You ran out of depth charges! The submarine escaped!\n");
            }

            System.out.println("Another submarine has been spotted! Would you like to engage?");
            String choice = scan.nextLine();
            while (choice.equals("")) {
                choice = scan.nextLine();
            }

            if (choice.equalsIgnoreCase("No") || choice.equalsIgnoreCase("n")) {
                break;
            }
        }

        scan.close();
    }
}
