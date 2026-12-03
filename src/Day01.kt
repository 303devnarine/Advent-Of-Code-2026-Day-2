import java.io.File

fun main() {

    // take in list of data values
    val inputFile = File("src/input.txt")

    // string to iterate through
    var waypoints = inputFile.readText().trim()

    val colorList = listOf('r', 'o', 'y', 'g', 'b', 'v')

    // keep track of distance traveled
    var distance = 0

    var current = 'r';

    // iterating through waypoints
    for (i in waypoints.indices) {
        // get difference of index
        var difference = colorList.indexOf(waypoints[i]) - colorList.indexOf(current)

        // make current into this waypoint @ i
        current = waypoints[i]

        // adjustment to make different nonnegative
        difference += if (difference > 0) 0 else 6
        distance += difference
        println("${difference} -> ${current}")

    }

    println("TOTAL DISTANCE: ${distance}")

    /* PART 2 */

    current = 'r'; distance = 0

    // repeats until empty string
    while (waypoints.isNotEmpty()) {
        var max = Int.MIN_VALUE
        var indexOfMax = 0
        for (i in 0..<waypoints.length) {

            // get difference of index
            var difference = colorList.indexOf(waypoints[i]) - colorList.indexOf(current)

            // adjustment
            difference += if (difference > 0) 0 else 6

            // store index of (current) max
            indexOfMax = if (difference > max) i else indexOfMax

            // store max
            max = if (difference > max) difference else max
        }

        // store current for max value
        current = waypoints[indexOfMax]

        // delete waypoint at stored index value
        waypoints = waypoints.substring(0, indexOfMax) + waypoints.substring(indexOfMax + 1)
        println("${waypoints}")

        // increment distance by maximum
        distance += max
        println(distance)

        // this definitely could have been implemented recursively
    }
}
