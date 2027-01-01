package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.groups;

import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.ActiveYOnNOff;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.DisconnectionInstructionNoteCancelQuotesOnlyQQuotesOnly;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Codec;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Flyweight;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Disconnection Instruction Occurrence.
 *
 * <p>
 * The guide states this block as (1 to 99 occurrences).
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class DisconnectionInstructionOccurrenceEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 10;

    /**
     * Where {@link #traderId()} starts, from the entry's start.
     */
    public static final int TRADER_ID_OFFSET = 0;

    /**
     * Where {@link #disconnectionInstructionNoteCancelQuotesOnlyQQuotesOnly()} starts, from the entry's start.
     */
    public static final int DISCONNECTION_INSTRUCTION_NOTE_CANCEL_QUOTES_ONLY_Q_QUOTES_ONLY_OFFSET = 8;

    /**
     * Where {@link #activeYOnNOff()} starts, from the entry's start.
     */
    public static final int ACTIVE_Y_ON_N_OFF_OFFSET = 9;

    private final TextView traderIdView = new TextView(8, (byte) '0', true, false);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public DisconnectionInstructionOccurrenceEntry() {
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
     * Identifies the Trader: 4 first characters = Firm identifier 4 last characters = Trader identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView traderId() {
        return traderIdView.wrap(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * Identifies the Trader: 4 first characters = Firm identifier 4 last characters = Trader identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long traderIdRaw() {
        return Codec.getLongBE(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * Type of cancellation: A = All Q = QuotesOnly O = OrdersOnly S = StopOrdersOnly M = MarketOrdersOnly
     *
     * @return the value, or null when the protocol declares none for {@link #disconnectionInstructionNoteCancelQuotesOnlyQQuotesOnlyRaw()}
     */
    public DisconnectionInstructionNoteCancelQuotesOnlyQQuotesOnly disconnectionInstructionNoteCancelQuotesOnlyQQuotesOnly() {
        return DisconnectionInstructionNoteCancelQuotesOnlyQQuotesOnly.get(disconnectionInstructionNoteCancelQuotesOnlyQQuotesOnlyRaw());
    }

    /**
     * Type of cancellation: A = All Q = QuotesOnly O = OrdersOnly S = StopOrdersOnly M = MarketOrdersOnly
     *
     * @return the value as it was sent
     */
    public char disconnectionInstructionNoteCancelQuotesOnlyQQuotesOnlyRaw() {
        return (char) (buffer.getByte(offset + DISCONNECTION_INSTRUCTION_NOTE_CANCEL_QUOTES_ONLY_Q_QUOTES_ONLY_OFFSET) & 0xFF);
    }

    /**
     * Y = Yes N = No
     *
     * @return the value, or null when the protocol declares none for {@link #activeYOnNOffRaw()}
     */
    public ActiveYOnNOff activeYOnNOff() {
        return ActiveYOnNOff.get(activeYOnNOffRaw());
    }

    /**
     * Y = Yes N = No
     *
     * @return the value as it was sent
     */
    public char activeYOnNOffRaw() {
        return (char) (buffer.getByte(offset + ACTIVE_Y_ON_N_OFF_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("traderId=").append(traderId());
        DisconnectionInstructionNoteCancelQuotesOnlyQQuotesOnly disconnectionInstructionNoteCancelQuotesOnlyQQuotesOnly = disconnectionInstructionNoteCancelQuotesOnlyQQuotesOnly();
        if (disconnectionInstructionNoteCancelQuotesOnlyQQuotesOnly == null) {
            builder.append(", disconnectionInstructionNoteCancelQuotesOnlyQQuotesOnly=").append(disconnectionInstructionNoteCancelQuotesOnlyQQuotesOnlyRaw());
        }
        else {
            builder.append(", disconnectionInstructionNoteCancelQuotesOnlyQQuotesOnly=").append(disconnectionInstructionNoteCancelQuotesOnlyQQuotesOnly.name());
        }
        ActiveYOnNOff activeYOnNOff = activeYOnNOff();
        if (activeYOnNOff == null) {
            builder.append(", activeYOnNOff=").append(activeYOnNOffRaw());
        }
        else {
            builder.append(", activeYOnNOff=").append(activeYOnNOff.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
