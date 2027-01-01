# RelevantLib
RelevantLib is a simple library for minecraft plugins, with the main focus to make some parts of
it easier, of course especially the ones I think are annoying. In case you run into any errors or unexpected behaviour, feel free
to open up [a new Issue](https://github.com/MiSkynet/RelevantLib/issues) and I'll try to fix it asap.

## Usage

### Installation
**Gradle**
```Gradle
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        mavenCentral()
        maven { url 'https://jitpack.io' }
    }
}

dependencies {
    implementation 'com.github.MiSkynet:RelevantLib:Tag'
}
```
**Maven**
```xml
<repositories>
    <repository>
        <id>jitpack.io</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>

<dependency>
    <groupId>com.github.MiSkynet</groupId>
    <artifactId>RelevantLib</artifactId>
    <version>Tag</version>
</dependency>
```
### Code usage

To get a detailed description how to use all methods, make sure to check the [Wiki](https://github.com/MiSkynet/RelevantLib/wiki).

## License

Please respect my [license](LICENSE). I just want to make the life for programmers easier ^^
