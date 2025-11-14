public class Player {
    int hp = 10;
    int posX;
    int posY;
    String image;
    void image (String image) {
        this.image = image;
    }
    void position (int posX, int posY) {
        this.posX = posX;
        this.posY = posY;
    }
    void damage (int damage) {
        this.hp = hp - damage;
    }
}
