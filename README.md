# jamwiki
Mirror of jamwiki from http://jamwiki.org and https://jamwiki.svn.sourceforge.net/svnroot/jamwiki/wiki/trunk

## Build

Requires Java 17+ (CI uses Java 21):

    mvn verify
    cd jamwiki-war && mvn jetty:run   # http://localhost:8080/jamwiki

## Using the artifacts as a Maven dependency

Every push to `master` publishes the artifacts to GitHub Packages. GitHub Packages
needs authentication even for public packages, so add a personal access token
(classic) with the `read:packages` scope to `~/.m2/settings.xml`:

```xml
<settings>
  <servers>
    <server>
      <id>github-jamwiki</id>
      <username>YOUR_GITHUB_LOGIN</username>
      <password>YOUR_TOKEN</password>
    </server>
  </servers>
</settings>
```

Then in your `pom.xml`:

```xml
<repositories>
  <repository>
    <id>github-jamwiki</id>
    <url>https://maven.pkg.github.com/oers/jamwiki</url>
    <snapshots><enabled>true</enabled></snapshots>
  </repository>
</repositories>

<dependency>
  <groupId>org.jamwiki</groupId>
  <artifactId>jamwiki-core</artifactId>
  <version>2.0-SNAPSHOT</version>
</dependency>
```
