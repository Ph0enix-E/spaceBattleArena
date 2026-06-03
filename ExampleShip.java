import java.awt.Color;

import ihs.apcs.spacebattle.*;
import ihs.apcs.spacebattle.commands.*;

public class ExampleShip extends BasicSpaceship {
    private int worldWidth;
    private int worldHeight;
    private Point midpoint;
    private boolean b;
    private boolean c;
    private boolean r;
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
        r = false;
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
        if (i == 0) {
            i += 1;
            return new FireTorpedoCommand('F');
        }
        if (i == 1) {
            i += 1;
            return new RepairCommand(1);
        }
        else if ((b == true) && (c == false)) {
            c = true;
            t = 0;
            i = 0;
            return new RotateCommand(getAngleToMidpoint(env));
        }
        else if ((b == true) && (c == true)) {
            t += 1;
            b = false;
            i = 0;
            return new ThrustCommand('B', 6.5, 1);
        }
        else if ((b == true) && (c == true) && (t < 7) && (ship.getPosition().getDistanceTo(midpoint) >= 325)) {
            t += 1;
            if (t >= 7) {
               b = false;
            }
            i = 0;
            return new ThrustCommand('B', 1, 1);
        }
        else if ((b == false) && (c == true)) {
            c = false;
            i = 0;
            return new BrakeCommand(0.01);
        }
        else if ((b == false) && (c == false) && (r == false)) {
           i = 0;
           b = true;
           return new IdleCommand(4.0);
        }
        return new IdleCommand(1.0);
    } 
  /*  {
         ObjectStatus ship = env.getShipStatus();
         int r = 0;
         if (b == true) {
            r = ship.getPosition().getAngleTo(midpoint);
            b = false;
            return new RotateCommand(getAngleToMidpoint(env));
         }
         else if (ship.getPosition().getAngleTo(midpoint) > r) {
            System.out.println(ship.getPosition().getAngleTo(midpoint));
            return new RotateCommand(getAngleToMidpoint(env));
         }
         //else if (ship.getPosition().getDistanceTo(midpoint) > 200) {
         //   return new ThrustCommand('B', 1, 1);
         //}
         //else if (ship.getPosition().getDistanceTo(midpoint) <= 200) {
         //   return new BrakeCommand(0.01);
         //}
         return new ThrustCommand('B', 1, 1); 
             } /*/
}