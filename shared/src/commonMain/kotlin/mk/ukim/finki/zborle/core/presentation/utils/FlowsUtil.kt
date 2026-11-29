package mk.ukim.finki.zborle.core.presentation.utils

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

/**
 * Combines seven flows into a single flow using the latest emitted values.
 *
 * Emits a new value whenever any source flow emits, after all seven flows
 * have emitted at least once.
 *
 * @param flow First source flow.
 * @param flow2 Second source flow.
 * @param flow3 Third source flow.
 * @param flow4 Fourth source flow.
 * @param flow5 Fifth source flow.
 * @param flow6 Sixth source flow.
 * @param flow7 Seventh source flow.
 * @param transform Suspended function that transforms the latest values into a result.
 * @return A flow emitting the transformed results.
 */
@Suppress("UNCHECKED_CAST")
fun <T1, T2, T3, T4, T5, T6, T7, R> combine(
    flow: Flow<T1>,
    flow2: Flow<T2>,
    flow3: Flow<T3>,
    flow4: Flow<T4>,
    flow5: Flow<T5>,
    flow6: Flow<T6>,
    flow7: Flow<T7>,
    transform: suspend (T1, T2, T3, T4, T5, T6, T7) -> R
): Flow<R> = combine(flow, flow2, flow3, flow4, flow5, flow6, flow7) { args: Array<*> ->
    transform(
        args[0] as T1,
        args[1] as T2,
        args[2] as T3,
        args[3] as T4,
        args[4] as T5,
        args[5] as T6,
        args[6] as T7,
    )
}
