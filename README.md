# jamwiki

[![Build](https://github.com/oers/jamwiki/actions/workflows/maven.yml/badge.svg)](https://github.com/oers/jamwiki/actions/workflows/maven.yml)

Mirror of jamwiki from http://jamwiki.org and https://jamwiki.svn.sourceforge.net/svnroot/jamwiki/wiki/trunk

## Build

Requires Java 17+ (CI uses Java 21). For local development the wiki runs on
Jetty 12 (EE8 environment, `javax.servlet`) via the Jetty Maven plugin:

    mvn verify
    cd jamwiki-war && mvn jetty:run   # http://localhost:8080/jamwiki

When deploying the WAR to your own servlet container on Java 17+, add the
`--add-opens` flags from `.mvn/jvm.config` to that container's JVM options
(needed by Ehcache 2.x).

## Using the artifacts as a Maven dependency

Every push to `master` publishes `-SNAPSHOT` artifacts to GitHub Packages, and every
release (see below) publishes the release version. GitHub Packages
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
  <version>1.4</version>
</dependency>
```

Use `1.4-SNAPSHOT` instead of `1.4` for the latest build from `master`.

## Releasing

Push a tag `v<version>`, for example:

    git tag v1.4 && git push origin v1.4

The release workflow builds and tests that version, publishes it to GitHub Packages,
and creates a GitHub Release with the WAR attached.
