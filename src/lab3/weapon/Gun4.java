package lab3.weapon;

// ============== класс Пистолет - задание 4.1 ==============
public class Gun4 extends Weapon {

    public Gun4(int ammo) {
        super(ammo); 
    }

    public void howMuchCartridges() { 
      System.out.println(this.ammo() + " - патронов в пистолете");
   }

   public void IsGunLoaded() { 
      if (this.ammo() > 0){
         System.out.println( "Пистолет заряжен");
      }
      else System.out.println("Пистолет разряжен");
   }

   public void Discharging() { 
      this.load(0);
      System.out.println( "Пистолет разряжен");
   }

    public void shoot() {
        if (this.ammo() > 0) {
            this.getAmmo(); 
            System.out.println("\nБах!");
        } else {
            System.out.println("\nКлац!");
        }
    }

    public void show() {
        this.shoot(); 
    }
}