SUMMARY = "Outils du TP a3s001"
LICENSE = "MIT"

inherit packagegroup

PACKAGES = "${PN}-utils"
RDEPENDS:${PN}-utils = "esme-gpio-toggle"
