SUMMARY = "Packagegroup ESME"
DESCRIPTION = "Regroupe les paquets applicatifs du layer meta-esme"
LICENSE = "MIT"

inherit packagegroup

RDEPENDS:${PN} = " \
    esme-gpio-toggle \
"

