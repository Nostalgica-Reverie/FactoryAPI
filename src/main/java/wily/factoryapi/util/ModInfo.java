package wily.factoryapi.util;

//? if fabric {
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.fabricmc.loader.api.metadata.Person;
//?} else if forge {
/*//? if <1.21.6 {
/^import net.minecraftforge.eventbus.api.IEventBus;
 ^///?} else {
import net.minecraftforge.eventbus.api.bus.BusGroup;
//?}
import net.minecraftforge.fml.ModContainer;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.javafmlmod.FMLModContainer;
import net.minecraftforge.fml.loading.moddiscovery.ModFileInfo;
import net.minecraftforge.forgespi.language.IModFileInfo;
import net.minecraftforge.forgespi.language.IModInfo;
*///?} else if neoforge {
/*import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.moddiscovery.ModFileInfo;
import net.neoforged.neoforgespi.language.IModFileInfo;
import net.neoforged.neoforgespi.language.IModInfo;
*///?}

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collection;
import java.util.Collections;
import java.util.Optional;
import java.util.Set;

public interface ModInfo {
    Collection<String> getAuthors();

    Optional<String> getHomepage();

    Optional<String> getIssues();

    Optional<String> getSources();

    Collection<String> getCredits();

    Collection<String> getLicense();

    String getDescription();

    Optional<String> getLogoFile(int i);

    Optional<Path> findResource(String s);

    default boolean containsResource(String s) {
        return findResource(s).isPresent();
    }

    default InputStream openResource(String s) throws IOException {
        return Files.newInputStream(findResource(s).orElseThrow());
    }

    String getId();

    String getVersion();

    String getName();

    ModContainer getContainer();

    default boolean isHidden(){
        return false;
    }

    //? if fabric {
    class Instance implements ModInfo {
        private final String modId;
        public final Optional<ModContainer> opt;

        public Instance(String id) {
            this.modId = id;
            this.opt = FabricLoader.getInstance().getModContainer(modId);
        }

        @Override
        public Collection<String> getAuthors() {
            return opt.map(c-> c.getMetadata().getAuthors().stream().map(Person::getName).toList()).orElse(Collections.emptyList());
        }

        @Override
        public Optional<String> getHomepage() {
            return opt.flatMap(c-> c.getMetadata().getContact().get("homepage"));
        }

        @Override
        public Optional<String> getIssues() {
            return opt.flatMap(c-> c.getMetadata().getContact().get("issues"));
        }

        @Override
        public Optional<String> getSources() {
            return opt.flatMap(c-> c.getMetadata().getContact().get("sources"));
        }

        @Override
        public Collection<String> getCredits() {
            return opt.map(c-> c.getMetadata().getContributors().stream().map(Person::getName).toList()).orElse(Collections.emptyList());
        }

        @Override
        public Collection<String> getLicense() {
            return opt.map(c-> c.getMetadata().getLicense()).orElse(Collections.emptyList());
        }

        @Override
        public String getDescription() {
            return opt.map(c -> c.getMetadata().getDescription()).orElse("");
        }

        @Override
        public Optional<String> getLogoFile(int i) {
            return opt.flatMap(c -> c.getMetadata().getIconPath(i));
        }

        @Override
        public Optional<Path> findResource(String s) {
            return opt.flatMap(c -> c.findPath(s));
        }

        @Override
        public String getId() {
            return modId;
        }

        @Override
        public String getVersion() {
            return opt.map(c -> c.getMetadata().getVersion().getFriendlyString()).orElse("");
        }

        @Override
        public String getName() {
            return opt.map(c -> c.getMetadata().getName()).orElse("");
        }

        @Override
        public boolean isHidden() {
            return opt.isPresent() && opt.get().getMetadata().containsCustomValue("fabric-api:module-lifecycle");
        }

        @Override
        public ModContainer getContainer() {
            return opt.orElse(null);
        }
    }
            //?} else if forge || neoforge {

    /*//? if neoforge {
    /^default IEventBus getBus() {
        return getContainer() == null ? null : getContainer().getEventBus();
    }
    ^///?} else if <1.21.6  {
    /^default IEventBus getBus() {
        return getContainer() == null ? null : ((FMLModContainer) getContainer()).getEventBus();
    }
    ^///?} else {
    default BusGroup getBus() {
        return getContainer() == null ? null : ((FMLModContainer) getContainer()).getModBusGroup();
    }
    //?}

    class Instance implements ModInfo {
        private final String modId;
        public final IModFileInfo info;
        public final Optional<? extends ModContainer> opt;

        public Instance(String id) {
            this.modId = id;
            this.info = ModList/^? if <26.1 || neoforge {^//^.get()^//^?}^/.getModFileById(modId);
            this.opt = ModList/^? if <26.1 || neoforge {^//^.get()^//^?}^/.getModContainerById(modId);
        }

        @Override
        public Collection<String> getAuthors() {
            return opt.flatMap(c -> c.getModInfo().getConfig().getConfigElement("authors").map(s-> Collections.singleton(String.valueOf(s)))).orElse(Collections.emptySet());
        }

        @Override
        public Optional<String> getHomepage() {
            return opt.flatMap(c -> c.getModInfo().getConfig().getConfigElement("displayURL").map(String::valueOf));
        }

        @Override
        public Optional<String> getIssues() {
            return Optional.ofNullable(info instanceof ModFileInfo i ? i.getIssueURL() : null).map(URL::toString);
        }

        @Override
        public Optional<String> getSources() {
            return Optional.empty();
        }

        @Override
        public Collection<String> getCredits() {
            return opt.flatMap(c -> c.getModInfo().getConfig().getConfigElement("credits").map(o-> Set.of(String.valueOf(o)))).orElse(Collections.emptySet());
        }

        @Override
        public Collection<String> getLicense() {
            return Collections.singleton(info.getLicense());
        }

        @Override
        public String getDescription() {
            return opt.map(c -> c.getModInfo().getDescription()).orElse("");
        }

        @Override
        public Optional<String> getLogoFile(int i) {
            return this.info.getMods().stream().filter(m->m.getModId().equals(modId)).findFirst().flatMap(IModInfo::getLogoFile);
        }

        @Override
        public Optional<Path> findResource(String s) {
            //? if forge || (neoforge && <1.21.9) {
            /^return Optional.of(this.info.getFile().findResource(s)).filter(Files::exists);
             ^///?} else if neoforge {
            /^return Optional.of(this.info.getFile().getFilePath().resolve(s));
            ^///?}
        }

        //? if neoforge && >=1.21.9 {
        /^@Override
        public boolean containsResource(String s) {
            return this.info.getFile().getContents().containsFile(s);
        }

        @Override
        public InputStream openResource(String s) throws IOException {
            return this.info.getFile().getContents().openFile(s);
        }
        ^///?}

        @Override
        public String getId() {
            return modId;
        }

        @Override
        public String getVersion() {
            return opt.map(c -> c.getModInfo().getVersion().toString()).orElse("");
        }

        @Override
        public String getName() {
            return opt.map(c -> c.getModInfo().getDisplayName()).orElse("");
        }

        @Override
        public ModContainer getContainer() {
            return opt.orElse(null);
        }
    }
    *///?}
}
