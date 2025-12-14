<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0"
                xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

    <xsl:output method="html" encoding="UTF-8" indent="yes"/>

    <xsl:template match="/Beer">
        <html>
            <head><title>Beer Catalog</title></head>
            <body>
                <h2>Beer Catalog</h2>
                <table border="1" cellpadding="6" cellspacing="0">
                    <tr>
                        <th>ID</th><th>Name</th><th>Type</th><th>Alcoholic</th><th>Manufacturer</th>
                    </tr>
                    <xsl:for-each select="BeerItem">
                        <tr>
                            <td><xsl:value-of select="@id"/></td>
                            <td><xsl:value-of select="Name"/></td>
                            <td><xsl:value-of select="Type"/></td>
                            <td><xsl:value-of select="Al"/></td>
                            <td><xsl:value-of select="Manufacturer"/></td>
                        </tr>
                    </xsl:for-each>
                </table>
            </body>
        </html>
    </xsl:template>

</xsl:stylesheet>
