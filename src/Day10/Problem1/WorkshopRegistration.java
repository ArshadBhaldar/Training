package Day10.Problem1;


public class WorkshopRegistration {
    public String name;
    public int seat_count;
    public int ticket_category;
    public boolean early_bird;
    public int subtotal;

    // ticket category 1: student and 2: professional

    WorkshopRegistration(String name, int seat_count, int ticket_category, boolean early_bird){
        this.name = name;
        this. seat_count = seat_count;
        this.ticket_category = ticket_category;
        this.early_bird = early_bird;
    }

    public int subtotal(){
        if(ticket_category == 1) {
            subtotal = this.seat_count * 1200;
        }else {
            subtotal = this.seat_count * 2000;
        }
        return subtotal;
    }

    public int earlyBirdDiscount(){
        if(early_bird){
            subtotal = subtotal - subtotal * 10 / 100;
        }
        return subtotal;
    }

    public int groupDiscount(){
        if(seat_count > 5){
            subtotal = subtotal - subtotal * 5 / 100;
        }
        return subtotal;
    }

    public int taxableAmount(){
        subtotal = subtotal + subtotal * 18 / 100;
        return subtotal;
    }

    public static void main(String[] args0){
        WorkshopRegistration person1 = new WorkshopRegistration("Arshad", 2, 1, true);

        System.out.println(person1.subtotal());

        System.out.println(person1.earlyBirdDiscount());

        System.out.println(person1.groupDiscount());

        System.out.println(person1.taxableAmount());

        //return final amount


    }
}

