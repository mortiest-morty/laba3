package lab3.weapon;

// ============== класс Пистолет - задание 8.2 ==============
public class Gun8 extends Weapon8 {

    public Gun8(int ammo) {
        super(ammo); 
    }

    public void shoot() {
        if (this.ammo > 0) {
            this.ammo--; 
            System.out.println("\nБах!");
        } else {
            System.out.println("\nКлац!");
        }
    }

    public void howMuchCartridges() { 
      System.out.println(this.ammo + " - патронов в пистолете");
   }

   public void IsGunLoaded() { 
      if (this.ammo > 0){
         System.out.println( "Пистолет заряжен");
      }
      else System.out.println("Пистолет разряжен");
   }

    public void Discharging() {
        this.ammo = 0; 
        System.out.println("Пистолет разряжен.");
    }
}