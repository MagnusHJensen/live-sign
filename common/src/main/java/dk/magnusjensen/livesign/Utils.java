package dk.magnusjensen.livesign;

import net.minecraft.resources.Identifier;

public class Utils {

    public static Identifier modLoc(String path) {
        return Identifier.fromNamespaceAndPath(Constants.MOD_ID, path);
    }
}
