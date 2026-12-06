SUMMARY = "Clignotement d’une GPIO avec libgpiod"
LICENSE = "CLOSED"
SRC_URI = "git://github.com/Arthur-Kalukin/esme-a3s001-gpio-toggle.git;protocol=https;branch=scarthgap"
SRCREV = "b8b977e5a1880a51c3d7067e4beed62e2989feb7"
S = "${WORKDIR}/git"

inherit pkgconfig update-rc.d

DEPENDS = "libgpiod"

do_configure() {
    pkg-config --exists 'libgpiod >= 1.6' 'libgpiod < 2.0' || \
        bbfatal "libgpiod doit être de version >= 1.6 et < 2.0"
}

do_compile() {
    oe_runmake
}

do_install() {
    oe_runmake INSTALL_DIR="${D}" install
}

INITSCRIPT_PACKAGES = "${PN}"
INITSCRIPT_NAME:${PN} = "esme-gpio26-toggle"
INITSCRIPT_PARAMS:${PN} = "start 99 3 4 5 . stop 01 0 1 2 6 ."
