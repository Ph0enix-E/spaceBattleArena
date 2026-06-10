import java.awt.Color;

import ihs.apcs.spacebattle.*;
import ihs.apcs.spacebattle.commands.*;

public class ExampleShip extends BasicSpaceship {
    private int worldWidth;
    private int worldHeight;
    private Point midpoint;
    private boolean b;
    private boolean c;
    private boolean findTheMiddle;
    private int i;
    private int t;
    public static void main(String[] args)
    {
        TextClient.run("10.56.98.121", new ExampleShip());
    }

    @Override
    public RegistrationData registerShip(int numImages, int worldWidth, int worldHeight)
    {
        this.worldWidth = worldWidth;
        this.worldHeight = worldHeight;
        this.midpoint = new Point((worldWidth / 2), (worldHeight / 2));
        b = true;
        c = false;
        findTheMiddle = false;
        i = 0;
        t = 0;
        return new RegistrationData("-", new Color(255, 255, 255), 0);
    }

    public int getAngleToMidpoint(Environment env) {
        ObjectStatus ship = env.getShipStatus();
        return ship.getPosition().getAngleTo(this.midpoint) - ship.getOrientation();
    }

    @Override
    public ShipCommand getNextCommand(BasicEnvironment env)
    {
        ObjectStatus ship = env.getShipStatus();
//        ship.getPosition().getDistanceTo(midpoint) > 100
        if (findTheMiddle == true) {
            if (Math.abs(ship.getOrientation() - ship.getPosition().getAngleTo(midpoint)) > 3) {
               return new RotateCommand(getAngleToMidpoint(env));
            }
            else if (ship.getPosition().getDistanceTo(midpoint) > 200) {
               return new ThrustCommand('B', 1, 1);
            }
            else if (ship.getPosition().getDistanceTo(midpoint) <= 200) {
               return new BrakeCommand(0.01);
            }
            return new RepairCommand(1);
        }
        else {
            if (Math.abs(ship.getSpeed()) < 15) {
               return new ThrustCommand('B', 1, 0.8);
             }
            else if ((ship.getHealth() < 91) && (ship.getEnergy() > 20)) {
               return new RepairCommand(1);
             }
            else if (Math.abs(ship.getSpeed()) > 20) {
                return new BrakeCommand(0.8);;
             }
            return new IdleCommand(1.0);
        }
        
    } 
  /*  {
         ObjectStatus ship = env.getShipStatus();
         if (Math.abs(ship.getOrientation() - ship.getPosition().getAngleTo(midpoint)) > 3) {
            return new RotateCommand(getAngleToMidpoint(env));
         }
         //else if (ship.getPosition().getDistanceTo(midpoint) > 200) {
         //   return new ThrustCommand('B', 1, 1);
         //}
         //else if (ship.getPosition().getDistanceTo(midpoint) <= 200) {
         //   return new BrakeCommand(0.01);
         //}
         return new RepairCommand(1); 
             } /*/
}