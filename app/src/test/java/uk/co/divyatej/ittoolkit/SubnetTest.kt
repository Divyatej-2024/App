package uk.co.divyatej.ittoolkit

import org.junit.Assert.*
import org.junit.Test

class SubnetTest {
    @Test fun ordinarySubnet() {
        val r = calculateSubnet("192.168.1.10", "24")!!
        assertEquals("192.168.1.0", r.network)
        assertEquals("192.168.1.255", r.broadcast)
        assertEquals(254L, r.hosts)
    }
    @Test fun boundaryPrefixes() {
        assertEquals(4294967294L, calculateSubnet("192.0.2.1", "0")!!.hosts)
        assertEquals(2L, calculateSubnet("192.0.2.1", "31")!!.hosts)
        assertEquals(1L, calculateSubnet("192.0.2.1", "32")!!.hosts)
    }
    @Test fun rejectsInvalidInput() {
        for (ip in listOf("256.0.0.1", "01.0.0.1", "+1.0.0.1", "1.2.3")) assertNull(calculateSubnet(ip, "24"))
        for (prefix in listOf("-1", "33", "+24", "")) assertNull(calculateSubnet("192.0.2.1", prefix))
    }
}
