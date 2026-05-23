let
  pkgs = import (fetchTarball {
    url = "https://github.com/NixOS/nixpkgs/archive/nixos-25.11.tar.gz";
    sha256 = "sha256:1n1lqgnk84mf28v23f3q8z6xwc79biqwqqy84cg75mrrpa65k4mx";
  }) { };
  jdk = pkgs.jdk25;
in
pkgs.buildMavenPackage rec {
  pname = "my-app";
  version = "1.0-SNAPSHOT";

  src = ./.;

  # Run `nix-build` with mvnHash = ""; to get the actual hash from the error output.
  mvnHash = "sha256-AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA=";

  inherit jdk;

  nativeBuildInputs = [ pkgs.makeWrapper ];

  installPhase = ''
    runHook preInstall
    mkdir -p $out/share/java $out/bin
    cp target/${pname}-${version}.jar $out/share/java/
    makeWrapper ${jdk}/bin/java $out/bin/run \
      --add-flags "-jar $out/share/java/${pname}-${version}.jar"
    runHook postInstall
  '';
}
