package lab3.weapon;

// ============== класс Пистолет - задание 1.5 ==============
public class Gun {
   protected int maxCartridges;
   protected int cartridges;

   public Gun() { 
      this.maxCartridges = 0;
      this.cartridges = 0;
   }

   public Gun(int x, int y) { 
      this.maxCartridges = x;
      this.cartridges = y;
   }

   public void setMaxCartridges(int x){ 
      this.maxCartridges = x;
   }

   public void setCartridges(int x) { 
      if (x < 0){
         throw new IllegalArgumentException("Кол-во патронов не может быть отрицательным!");
      }
      if (x > this.maxCartridges) {
         System.out.println("Возвращено лишних патронов: " + (x - this.maxCartridges));
         x = this.maxCartridges;
      }

      this.cartridges = x;
   }

   public int getCartridges() { 
      return this.cartridges;
   }

   public int getMaxCartridges() { 
      return this.maxCartridges;
   }

   public void howMuchCartridges() { 
      System.out.println(this.cartridges + " - патронов в пистолете");
   }

   public void IsGunLoaded() { 
      if (this.cartridges > 0){
         System.out.println( "Пистолет заряжен");
      }
      else System.out.println("Пистолет разряжен");
   }

   public void Discharging() { 
      this.cartridges = 0;
      System.out.println( "Пистолет разряжен");
   }

   public String toString() {
      if (this.cartridges == 0) {
         return "\nКлац!";
      } 
      else {
         --this.cartridges;
         return "\nБах!";
      }
   }

   public void show() { 
      System.out.println(this.toString());
   }
}