/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.plugin;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.md_5.bungee.api.plugin.PluginDescription;
import org.apache.maven.repository.internal.MavenRepositorySystemUtils;
import org.eclipse.aether.DefaultRepositorySystemSession;
import org.eclipse.aether.RepositorySystem;
import org.eclipse.aether.artifact.Artifact;
import org.eclipse.aether.artifact.DefaultArtifact;
import org.eclipse.aether.collection.CollectRequest;
import org.eclipse.aether.connector.basic.BasicRepositoryConnectorFactory;
import org.eclipse.aether.graph.Dependency;
import org.eclipse.aether.impl.DefaultServiceLocator;
import org.eclipse.aether.repository.LocalRepository;
import org.eclipse.aether.repository.RemoteRepository;
import org.eclipse.aether.resolution.ArtifactResult;
import org.eclipse.aether.resolution.DependencyRequest;
import org.eclipse.aether.resolution.DependencyResolutionException;
import org.eclipse.aether.resolution.DependencyResult;
import org.eclipse.aether.spi.connector.RepositoryConnectorFactory;
import org.eclipse.aether.spi.connector.transport.TransporterFactory;
import org.eclipse.aether.transfer.AbstractTransferListener;
import org.eclipse.aether.transfer.TransferCancelledException;
import org.eclipse.aether.transfer.TransferEvent;
import org.eclipse.aether.transport.http.HttpTransporterFactory;

class LibraryLoader {
    private final Logger logger;
    private final RepositorySystem repository;
    private final DefaultRepositorySystemSession session;
    private final List<RemoteRepository> repositories;

    public LibraryLoader(final Logger logger) {
        this.logger = logger;
        DefaultServiceLocator defaultServiceLocator = MavenRepositorySystemUtils.newServiceLocator();
        defaultServiceLocator.addService(RepositoryConnectorFactory.class, BasicRepositoryConnectorFactory.class);
        defaultServiceLocator.addService(TransporterFactory.class, HttpTransporterFactory.class);
        this.repository = defaultServiceLocator.getService(RepositorySystem.class);
        this.session = MavenRepositorySystemUtils.newSession();
        this.session.setChecksumPolicy("fail");
        this.session.setLocalRepositoryManager(this.repository.newLocalRepositoryManager(this.session, new LocalRepository("libraries")));
        this.session.setTransferListener(new AbstractTransferListener(){

            @Override
            public void transferStarted(TransferEvent transferEvent) throws TransferCancelledException {
                logger.log(Level.INFO, "Downloading {0}", transferEvent.getResource().getRepositoryUrl() + transferEvent.getResource().getResourceName());
            }
        });
        this.session.setReadOnly();
        this.repositories = this.repository.newResolutionRepositories(this.session, Arrays.asList(new RemoteRepository.Builder("central", "default", "https://repo.maven.apache.org/maven2").build()));
    }

    public ClassLoader createLoader(PluginDescription pluginDescription) {
        DependencyResult dependencyResult;
        Object object;
        if (pluginDescription.getLibraries().isEmpty()) {
            return null;
        }
        this.logger.log(Level.INFO, "[{0}] Loading {1} libraries... please wait", new Object[]{pluginDescription.getName(), pluginDescription.getLibraries().size()});
        ArrayList<Dependency> arrayList = new ArrayList<Dependency>();
        for (String object22 : pluginDescription.getLibraries()) {
            object = new DefaultArtifact(object22);
            Dependency dependency = new Dependency((Artifact)object, null);
            arrayList.add(dependency);
        }
        try {
            dependencyResult = this.repository.resolveDependencies(this.session, new DependencyRequest(new CollectRequest((Dependency)null, arrayList, this.repositories), null));
        }
        catch (DependencyResolutionException dependencyResolutionException) {
            throw new RuntimeException("Error resolving libraries", dependencyResolutionException);
        }
        ArrayList<URL> arrayList2 = new ArrayList<URL>();
        for (ArtifactResult artifactResult : dependencyResult.getArtifactResults()) {
            URL uRL;
            File file = artifactResult.getArtifact().getFile();
            try {
                uRL = file.toURI().toURL();
            }
            catch (MalformedURLException malformedURLException) {
                throw new AssertionError((Object)malformedURLException);
            }
            arrayList2.add(uRL);
            this.logger.log(Level.INFO, "[{0}] Loaded library {1}", new Object[]{pluginDescription.getName(), file});
        }
        object = new URLClassLoader(arrayList2.toArray(new URL[0]));
        return object;
    }
}

