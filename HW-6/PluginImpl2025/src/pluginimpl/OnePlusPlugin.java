package pluginimpl;
import plugininterface.DevicePlugin;
public class OnePlusPlugin  implements DevicePlugin {
@Override
public void assess() {
System.out.println("Assessing OnePlus device...");
}
}