package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.groups;

import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.LimitType;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.UsageStatus;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Codec;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Flyweight;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Risk Limits Usage Occurrence.
 *
 * <p>
 * The guide states this block as (1 to 350 occurrences).
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class RiskLimitsUsageOccurrenceEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 28;

    /**
     * Where {@link #usageTrader()} starts, from the entry's start.
     */
    public static final int USAGE_TRADER_OFFSET = 0;

    /**
     * Where {@link #usageGroup()} starts, from the entry's start.
     */
    public static final int USAGE_GROUP_OFFSET = 4;

    /**
     * Where {@link #usageStatus()} starts, from the entry's start.
     */
    public static final int USAGE_STATUS_OFFSET = 6;

    /**
     * Where {@link #limitType()} starts, from the entry's start.
     */
    public static final int LIMIT_TYPE_OFFSET = 7;

    /**
     * Where {@link #currentUsage()} starts, from the entry's start.
     */
    public static final int CURRENT_USAGE_OFFSET = 8;

    /**
     * Where {@link #limitValue()} starts, from the entry's start.
     */
    public static final int LIMIT_VALUE_OFFSET = 18;

    private final TextView usageTraderView = new TextView(4, (byte) '0', true, false);

    private final TextView usageGroupView = new TextView(2, (byte) '0', true, false);

    private final TextView currentUsageView = new TextView(10, (byte) '0', true, false);

    private final TextView limitValueView = new TextView(10, (byte) '0', true, false);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public RiskLimitsUsageOccurrenceEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * Last four (4) Characters of the Trader ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView usageTrader() {
        return usageTraderView.wrap(buffer, offset + USAGE_TRADER_OFFSET);
    }

    /**
     * Last four (4) Characters of the Trader ID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long usageTraderRaw() {
        return (Codec.getIntBE(buffer, offset + USAGE_TRADER_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Group identification within the system. A group is composed of instruments.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView usageGroup() {
        return usageGroupView.wrap(buffer, offset + USAGE_GROUP_OFFSET);
    }

    /**
     * Group identification within the system. A group is composed of instruments.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long usageGroupRaw() {
        return (Codec.getShortBE(buffer, offset + USAGE_GROUP_OFFSET) & 0xFFFFL);
    }

    /**
     * Status of current usage vs limit: I = Info (current usage is below the warning level) L = Limit (usage is at or above the limit) R = Rejection (an order was rejected because either the limit is reached, or accepting the order would cause the limit to be exceeded) W = Warning (current usage is over the warning level)
     *
     * @return the value, or null when the protocol declares none for {@link #usageStatusRaw()}
     */
    public UsageStatus usageStatus() {
        return UsageStatus.get(usageStatusRaw());
    }

    /**
     * Status of current usage vs limit: I = Info (current usage is below the warning level) L = Limit (usage is at or above the limit) R = Rejection (an order was rejected because either the limit is reached, or accepting the order would cause the limit to be exceeded) W = Warning (current usage is over the warning level)
     *
     * @return the value as it was sent
     */
    public char usageStatusRaw() {
        return (char) (buffer.getByte(offset + USAGE_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Type of limit: 1 = Net Exposure 2 = Long Exposure 3 = Short Exposure 4 = Net Position 5 = Long Position 6 = Short Position
     *
     * @return the value, or null when the protocol declares none for {@link #limitTypeRaw()}
     */
    public LimitType limitType() {
        return LimitType.get(limitTypeRaw());
    }

    /**
     * Type of limit: 1 = Net Exposure 2 = Long Exposure 3 = Short Exposure 4 = Net Position 5 = Long Position 6 = Short Position
     *
     * @return the value as it was sent
     */
    public char limitTypeRaw() {
        return (char) (buffer.getByte(offset + LIMIT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Represents price or quantity. Actual container type is context dependent. Note: Price or Quantity field contains a price when limit type is an Exposure Limit, o a quantity when limit type is a Position Limit.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currentUsage() {
        return currentUsageView.wrap(buffer, offset + CURRENT_USAGE_OFFSET);
    }

    /**
     * Represents price or quantity. Actual container type is context dependent. Note: Price or Quantity field contains a price when limit type is an Exposure Limit, o a quantity when limit type is a Position Limit.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView limitValue() {
        return limitValueView.wrap(buffer, offset + LIMIT_VALUE_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("usageTrader=").append(usageTrader());
        builder.append(", usageGroup=").append(usageGroup());
        UsageStatus usageStatus = usageStatus();
        if (usageStatus == null) {
            builder.append(", usageStatus=").append(usageStatusRaw());
        }
        else {
            builder.append(", usageStatus=").append(usageStatus.name());
        }
        LimitType limitType = limitType();
        if (limitType == null) {
            builder.append(", limitType=").append(limitTypeRaw());
        }
        else {
            builder.append(", limitType=").append(limitType.name());
        }
        builder.append(", currentUsage=").append(currentUsage());
        builder.append(", limitValue=").append(limitValue());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
