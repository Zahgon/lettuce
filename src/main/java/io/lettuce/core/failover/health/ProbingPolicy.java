package io.lettuce.core.failover.health;

import io.lettuce.core.annotations.Experimental;

/**
 * Interface for probing policies.
 *
 * <p>
 * A probing policy determines when to stop probing based on the results of previous probes.
 * </p>
 * <p>
 * The policy is evaluated after each probe, and the decision to continue, succeed, or fail is based on the number of remaining
 * probes, successes, and failures.
 * </p>
 *
 * @author Ali Takavci
 * @author Ivo Gaydazhiev
 * @since 7.4
 */
@Experimental
public interface ProbingPolicy {

    enum Decision {

        CONTINUE, SUCCESS, FAIL
    }

    Decision evaluate(ProbeContext data);

    interface ProbeContext {

        int getRemainingProbes();

        int getSuccesses();

        int getFails();
    }

    class BuiltIn {

        public static final ProbingPolicy ALL_SUCCESS = new AllSuccessPolicy();

        public static final ProbingPolicy ANY_SUCCESS = new AnySuccessPolicy();

        public static final ProbingPolicy MAJORITY_SUCCESS = new MajoritySuccessPolicy();

        /*
         * All probes need to be healthy. If a database doesn’t pass the health check for numProbes times, then the check wasn’t
         * successful. This means you can stop probing after you got the first failed health check (e.g., timeout or unhealthy
         * status)
         */
        private static class AllSuccessPolicy implements ProbingPolicy {

            @Override
            public Decision evaluate(ProbeContext ctx) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        /*
         * A database is healthy if at least one probe returned a healthy status. You can stop probing as soon as you got the
         * first healthy status.
         */
        private static class AnySuccessPolicy implements ProbingPolicy {

            @Override
            public Decision evaluate(ProbeContext ctx) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        /*
         * A database is healthy if the majority of probes returned ‘healthy’. This means you can stop probing as soon as the
         * majority can’t be guaranteed any more (e.g., you have 4 probes and 2 of them failed), or as soon as the majority is
         * reached (e.g., 3 out of 4 were healthy)
         */
        private static class MajoritySuccessPolicy implements ProbingPolicy {

            @Override
            public Decision evaluate(ProbeContext ctx) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
    }
}
