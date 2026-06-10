package com.example.booking.dataprovider.service

/**
 * mock 实现
 */
class MockBookingService : IBookingService {

    //mock 数据 1722409261
    private val data = "{\n" +
            "    \"shipReference\": \"ABCDEF\",\n" +
            "    \"shipToken\": \"AAAABBBCCCCDDD\",\n" +
            "    \"canIssueTicketChecking\": false,\n" +
            "    \"expiryTime\": \"1783673066\",\n" +
            "    \"duration\": 2430,\n" +
            "    \"segments\":\n" +
            "    [\n" +
            "        {\n" +
            "            \"id\": 1,\n" +
            "            \"originAndDestinationPair\":\n" +
            "            {\n" +
            "                \"destination\":\n" +
            "                {\n" +
            "                    \"code\": \"BBB\",\n" +
            "                    \"displayName\": \"BBB DisplayName\",\n" +
            "                    \"url\": \"www.ship.com\"\n" +
            "                },\n" +
            "                \"destinationCity\": \"BBB City\",\n" +
            "                \"origin\":\n" +
            "                {\n" +
            "                    \"code\": \"AAA\",\n" +
            "                    \"displayName\": \"AAA DisplayName\",\n" +
            "                    \"url\": \"www.ship.com\"\n" +
            "                },\n" +
            "                \"originCity\": \"AAA City\"\n" +
            "            }\n" +
            "        },\n" +
            "        {\n" +
            "            \"id\": 2,\n" +
            "            \"originAndDestinationPair\":\n" +
            "            {\n" +
            "                \"destination\":\n" +
            "                {\n" +
            "                    \"code\": \"CCC\",\n" +
            "                    \"displayName\": \"CCC DisplayName\",\n" +
            "                    \"url\": \"www.ship.com\"\n" +
            "                },\n" +
            "                \"destinationCity\": \"CCC\",\n" +
            "                \"origin\":\n" +
            "                {\n" +
            "                    \"code\": \"BBB\",\n" +
            "                    \"displayName\": \"BBB DisplayName\",\n" +
            "                    \"url\": \"www.ship.com\"\n" +
            "                },\n" +
            "                \"originCity\": \"BBB City\"\n" +
            "            }\n" +
            "        }\n" +
            "    ]\n" +
            "}\n"

    /**
     * 获取booking数据
     */
    override suspend fun fetchBookingJson(): String {
        return data
    }
}