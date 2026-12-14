public class Card {
    private int num;

    public Card(int num){
        this.num = num;
    }

    public int getValue(){ return num; }

    //Face values go above 10
    public boolean isFace() {
        if (num >= 11) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * When the card is a face value, return the correct
     * amount of chances each face should return.
     *
     * @return number of chances a face card will give
     */
    public int getChances(){
        if (isFace()){
            return num - 10;
        }
        else {
            return 0;
        }
    }

    public boolean equals(Card card){
        return num == card.getValue();
    }

    public boolean equals (int number){
        return num == number;
    }
}
