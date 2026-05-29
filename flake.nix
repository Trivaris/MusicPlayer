{
  description = "A very basic flake";

  inputs.nixpkgs.url = "github:nixos/nixpkgs?ref=nixos-unstable";

  outputs = { self, nixpkgs }:
  let 
    system = "x86_64-linux";
    pkgs = import nixpkgs { inherit system; };
    jdk-version = "21";
    jdk = pkgs."jdk${jdk-version}";
    kotlin-lsp = pkgs.kotlin-language-server;

    libs = [
      pkgs.libX11
      pkgs.libGL
      pkgs.fontconfig
      pkgs.libxrender
      pkgs.libxtst
      pkgs.libxi
      pkgs.alsa-lib-with-plugins
    ];
  in 
  {
    devShells.${system}.default = pkgs.mkShell {
      buildInputs = [
        pkgs.gradle_9
        pkgs.kotlin
        jdk
      ] ++ libs;

      shellHook = ''
        mkdir -p ./.vscode/
        rm -rf ./.vscode/settings.json
        ln -s ${self.packages.${system}.vscode-settings-kotlin} ./.vscode/settings.json

        export LD_LIBRARY_PATH=${pkgs.lib.makeLibraryPath libs}:$LD_LIBRARY_PATH
      '';
    };

    packages.${system}.vscode-settings-kotlin =
    let
      rawSettings = pkgs.writeText "settings.json" (
        builtins.toJSON {
          "java.compile.nullAnalysis.mode" = "automatic";
          "java.configuration.updateBuildConfiguration" = "interactive";
          "java.jdt.ls.java.home" = jdk.home;
          "kotlin.java.home" = jdk.home;
          "kotlin.languageServer.path" = pkgs.lib.getExe kotlin-lsp;
          "kotlin.compiler.jvm.target" = jdk-version;

          "java.configuration.runtimes" = [
            {
              name = "JavaSE-${jdk-version}";
              path = "${jdk.home}";
              default = true;
            }
          ];
        }
      );
    in
    pkgs.runCommand "settings.json" {
      nativeBuildInputs = [ pkgs.jq ];
    } "jq . ${rawSettings} > $out";
  };
}
