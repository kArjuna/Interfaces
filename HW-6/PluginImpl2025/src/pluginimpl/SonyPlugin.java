package pluginimpl;
import plugininterface.DevicePlugin;
public class SonyPlugin implements DevicePlugin {
@Override
public void assess() {
System.out.println("Assessing Sony device...");
}
}