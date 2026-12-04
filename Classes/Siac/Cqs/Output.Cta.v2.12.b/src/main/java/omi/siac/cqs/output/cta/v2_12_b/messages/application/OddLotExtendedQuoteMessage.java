package omi.siac.cqs.output.cta.v2_12_b.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.siac.cqs.output.cta.v2_12_b.fields.BoloIndicatorField;
import omi.siac.cqs.output.cta.v2_12_b.fields.ClearPriorOddLotQuotesField;
import omi.siac.cqs.output.cta.v2_12_b.fields.CountOfOddLotBidAppendagesField;
import omi.siac.cqs.output.cta.v2_12_b.fields.CountOfOddLotOfferAppendagesField;
import omi.siac.cqs.output.cta.v2_12_b.fields.MessageIdField;
import omi.siac.cqs.output.cta.v2_12_b.fields.ParticipantIdField;
import omi.siac.cqs.output.cta.v2_12_b.fields.ParticipantReferenceNumberField;
import omi.siac.cqs.output.cta.v2_12_b.fields.SecuritySymbolField;
import omi.siac.cqs.output.cta.v2_12_b.fields.TransactionIdField;
import omi.siac.cqs.output.cta.v2_12_b.groups.OddLotBidExtendedQuoteAppendageEntry;
import omi.siac.cqs.output.cta.v2_12_b.groups.OddLotBidExtendedQuoteAppendageList;
import omi.siac.cqs.output.cta.v2_12_b.groups.OddLotOfferExtendedQuoteAppendageEntry;
import omi.siac.cqs.output.cta.v2_12_b.groups.OddLotOfferExtendedQuoteAppendageList;
import omi.siac.cqs.output.cta.v2_12_b.structs.BestOddLotBidAppendage;
import omi.siac.cqs.output.cta.v2_12_b.structs.BestOddLotOfferAppendage;
import omi.siac.cqs.output.cta.v2_12_b.structs.Timestamp;
import omi.siac.cqs.output.cta.v2_12_b.types.Field;
import omi.siac.cqs.output.cta.v2_12_b.types.Message;
import omi.siac.cqs.output.cta.v2_12_b.types.PrintOptions;

/**
 * Represents the OddLotExtendedQuoteMessage message from the Output protocol.
 *
 * <p>Reports odd lot bids and offers via the optional repeatable Odd Lot Extended Quote Appendages; an odd lot quote from any Participant including FINRA ADF can be published via this message</p>
 */
public final class OddLotExtendedQuoteMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'T';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 37;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Odd Lot Extended Quote Message";

    /**
     * Identifies the Participant or Processor that generated the message
     */
    private final ParticipantIdField participantId = new ParticipantIdField();

    /**
     * The Message ID identifies the individual message within the block beginning with number one
     */
    private final MessageIdField messageId = new MessageIdField();

    /**
     * The Transaction ID will be populated by CQS and is Reserved for Internal Use only
     */
    private final TransactionIdField transactionId = new TransactionIdField();

    /**
     * Participant Reference Number is a pass-thru of the inbound Participant Reference number assigned to a transaction
     */
    private final ParticipantReferenceNumberField participantReferenceNumber = new ParticipantReferenceNumberField();

    /**
     * Contains the security symbol. Left justified, space-filled
     */
    private final SecuritySymbolField securitySymbol = new SecuritySymbolField();

    /**
     * Indicates the effect the new quote has on the Best Odd Lot (OL) Bid and/or Best Odd Lot (OL) Offer, and whether BOLO appendages follow
     */
    private final BoloIndicatorField boloIndicator = new BoloIndicatorField();

    /**
     * Identifies whether to clear all previously reported odd lot bids and/or offers for the Participant identified by the Participant ID field on the message header
     */
    private final ClearPriorOddLotQuotesField clearPriorOddLotQuotes = new ClearPriorOddLotQuotesField();

    /**
     * Identifies the number of odd lot bid appendages on a quote message (0 - 255)
     */
    private final CountOfOddLotBidAppendagesField countOfOddLotBidAppendages = new CountOfOddLotBidAppendagesField();

    /**
     * Identifies the number of odd lot offer appendages on a quote message (0 - 255)
     */
    private final CountOfOddLotOfferAppendagesField countOfOddLotOfferAppendages = new CountOfOddLotOfferAppendagesField();

    /**
     * Repeating Odd Lot Extended Quote Appendage for the bid side
     */
    private final OddLotBidExtendedQuoteAppendageList oddLotBidExtendedQuoteAppendage = new OddLotBidExtendedQuoteAppendageList();

    /**
     * Repeating Odd Lot Extended Quote Appendage for the offer side
     */
    private final OddLotOfferExtendedQuoteAppendageList oddLotOfferExtendedQuoteAppendage = new OddLotOfferExtendedQuoteAppendageList();

    /**
     * Timestamp 1
     */
    private final Timestamp timestampField = new Timestamp();

    /**
     * Best Odd Lot Bid Appendage
     */
    private final BestOddLotBidAppendage bestOddLotBidAppendage = new BestOddLotBidAppendage();

    /**
     * Best Odd Lot Offer Appendage
     */
    private final BestOddLotOfferAppendage bestOddLotOfferAppendage = new BestOddLotOfferAppendage();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(participantId), timestampField.fields(), List.<Field>of(messageId), List.<Field>of(transactionId), List.<Field>of(participantReferenceNumber), List.<Field>of(securitySymbol), List.<Field>of(boloIndicator), List.<Field>of(clearPriorOddLotQuotes), List.<Field>of(countOfOddLotBidAppendages), List.<Field>of(countOfOddLotOfferAppendages)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Identifies the Participant or Processor that generated the message
     *
     * @return the ParticipantId field
     */
    public ParticipantIdField participantId() {
        return participantId;
    }

    /**
     * The Message ID identifies the individual message within the block beginning with number one
     *
     * @return the MessageId field
     */
    public MessageIdField messageId() {
        return messageId;
    }

    /**
     * The Transaction ID will be populated by CQS and is Reserved for Internal Use only
     *
     * @return the TransactionId field
     */
    public TransactionIdField transactionId() {
        return transactionId;
    }

    /**
     * Participant Reference Number is a pass-thru of the inbound Participant Reference number assigned to a transaction
     *
     * @return the ParticipantReferenceNumber field
     */
    public ParticipantReferenceNumberField participantReferenceNumber() {
        return participantReferenceNumber;
    }

    /**
     * Contains the security symbol. Left justified, space-filled
     *
     * @return the SecuritySymbol field
     */
    public SecuritySymbolField securitySymbol() {
        return securitySymbol;
    }

    /**
     * Indicates the effect the new quote has on the Best Odd Lot (OL) Bid and/or Best Odd Lot (OL) Offer, and whether BOLO appendages follow
     *
     * @return the BoloIndicator field
     */
    public BoloIndicatorField boloIndicator() {
        return boloIndicator;
    }

    /**
     * Identifies whether to clear all previously reported odd lot bids and/or offers for the Participant identified by the Participant ID field on the message header
     *
     * @return the ClearPriorOddLotQuotes field
     */
    public ClearPriorOddLotQuotesField clearPriorOddLotQuotes() {
        return clearPriorOddLotQuotes;
    }

    /**
     * Identifies the number of odd lot bid appendages on a quote message (0 - 255)
     *
     * @return the CountOfOddLotBidAppendages field
     */
    public CountOfOddLotBidAppendagesField countOfOddLotBidAppendages() {
        return countOfOddLotBidAppendages;
    }

    /**
     * Identifies the number of odd lot offer appendages on a quote message (0 - 255)
     *
     * @return the CountOfOddLotOfferAppendages field
     */
    public CountOfOddLotOfferAppendagesField countOfOddLotOfferAppendages() {
        return countOfOddLotOfferAppendages;
    }

    /**
     * Repeating Odd Lot Extended Quote Appendage for the bid side
     *
     * <p>Encode writes this list's size to the CountOfOddLotBidAppendages field.</p>
     *
     * @return the OddLotBidExtendedQuoteAppendage entries
     */
    public OddLotBidExtendedQuoteAppendageList oddLotBidExtendedQuoteAppendage() {
        return oddLotBidExtendedQuoteAppendage;
    }

    /**
     * Repeating Odd Lot Extended Quote Appendage for the offer side
     *
     * <p>Encode writes this list's size to the CountOfOddLotOfferAppendages field.</p>
     *
     * @return the OddLotOfferExtendedQuoteAppendage entries
     */
    public OddLotOfferExtendedQuoteAppendageList oddLotOfferExtendedQuoteAppendage() {
        return oddLotOfferExtendedQuoteAppendage;
    }

    /**
     * Timestamp 1
     *
     * @return the Timestamp record
     */
    public Timestamp timestampField() {
        return timestampField;
    }

    /**
     * Best Odd Lot Bid Appendage
     *
     * @return the BestOddLotBidAppendage record
     */
    public BestOddLotBidAppendage bestOddLotBidAppendage() {
        return bestOddLotBidAppendage;
    }

    /**
     * Best Odd Lot Offer Appendage
     *
     * @return the BestOddLotOfferAppendage record
     */
    public BestOddLotOfferAppendage bestOddLotOfferAppendage() {
        return bestOddLotOfferAppendage;
    }

    /**
     * Returns whether the fields before the BestOddLotBidAppendage put it on the wire.
     *
     * <p>Decode reads the BestOddLotBidAppendage where this holds, and encode writes it where this holds, refusing a field holding a value this leaves off the wire, or none this puts on it.</p>
     *
     * @return true when the BestOddLotBidAppendage is on the wire
     */
    public boolean bestOddLotBidAppendagePresent() {
        return (boloIndicator.rawValue() == 'M') || (boloIndicator.rawValue() == 'N') || (boloIndicator.rawValue() == 'O') || (boloIndicator.rawValue() == 'P');
    }

    /**
     * Returns whether the fields before the BestOddLotOfferAppendage put it on the wire.
     *
     * <p>Decode reads the BestOddLotOfferAppendage where this holds, and encode writes it where this holds, refusing a field holding a value this leaves off the wire, or none this puts on it.</p>
     *
     * @return true when the BestOddLotOfferAppendage is on the wire
     */
    public boolean bestOddLotOfferAppendagePresent() {
        return (boloIndicator.rawValue() == 'C') || (boloIndicator.rawValue() == 'G') || (boloIndicator.rawValue() == 'K') || (boloIndicator.rawValue() == 'O');
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + oddLotBidExtendedQuoteAppendage.byteLength() + oddLotOfferExtendedQuoteAppendage.byteLength() + (bestOddLotBidAppendagePresent() ? bestOddLotBidAppendage.byteLength() : 0) + (bestOddLotOfferAppendagePresent() ? bestOddLotOfferAppendage.byteLength() : 0);
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!participantId.parse(data, cursor)) {
            return false;
        }
        cursor += ParticipantIdField.BYTE_LENGTH;
        if (!timestampField.parseFrom(data, cursor, end - 28)) {
            return false;
        }
        cursor += timestampField.byteLength();
        if (!messageId.parse(data, cursor)) {
            return false;
        }
        cursor += MessageIdField.BYTE_LENGTH;
        if (!transactionId.parse(data, cursor)) {
            return false;
        }
        cursor += TransactionIdField.BYTE_LENGTH;
        if (!participantReferenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += ParticipantReferenceNumberField.BYTE_LENGTH;
        if (!securitySymbol.parse(data, cursor)) {
            return false;
        }
        cursor += SecuritySymbolField.BYTE_LENGTH;
        if (!boloIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += BoloIndicatorField.BYTE_LENGTH;
        if (!clearPriorOddLotQuotes.parse(data, cursor)) {
            return false;
        }
        cursor += ClearPriorOddLotQuotesField.BYTE_LENGTH;
        if (!countOfOddLotBidAppendages.parse(data, cursor)) {
            return false;
        }
        cursor += CountOfOddLotBidAppendagesField.BYTE_LENGTH;
        if (!countOfOddLotOfferAppendages.parse(data, cursor)) {
            return false;
        }
        cursor += CountOfOddLotOfferAppendagesField.BYTE_LENGTH;
        if (!oddLotBidExtendedQuoteAppendage.parse(data, cursor, end, countOfOddLotBidAppendages.value())) {
            return false;
        }
        cursor += oddLotBidExtendedQuoteAppendage.byteLength();
        if (end - cursor < 0) {
            return false;
        }
        if (!oddLotOfferExtendedQuoteAppendage.parse(data, cursor, end, countOfOddLotOfferAppendages.value())) {
            return false;
        }
        cursor += oddLotOfferExtendedQuoteAppendage.byteLength();
        if (end - cursor < 0) {
            return false;
        }
        if (bestOddLotBidAppendagePresent()) {
            if (!bestOddLotBidAppendage.parseFrom(data, cursor, end)) {
                return false;
            }
            cursor += bestOddLotBidAppendage.byteLength();
        }
        if (end - cursor < 0) {
            return false;
        }
        if (bestOddLotOfferAppendagePresent()) {
            if (!bestOddLotOfferAppendage.parseFrom(data, cursor, end)) {
                return false;
            }
            cursor += bestOddLotOfferAppendage.byteLength();
        }

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (oddLotBidExtendedQuoteAppendage.size() > 255) {
            throw new IllegalStateException("oddLotBidExtendedQuoteAppendage holds " + oddLotBidExtendedQuoteAppendage.size() + " entries, more than its count field can state");
        }
        if (oddLotOfferExtendedQuoteAppendage.size() > 255) {
            throw new IllegalStateException("oddLotOfferExtendedQuoteAppendage holds " + oddLotOfferExtendedQuoteAppendage.size() + " entries, more than its count field can state");
        }
        countOfOddLotBidAppendages.value((short) oddLotBidExtendedQuoteAppendage.size());
        countOfOddLotOfferAppendages.value((short) oddLotOfferExtendedQuoteAppendage.size());
        int cursor = offset;
        cursor = participantId.encode(data, cursor);
        cursor = timestampField.encode(data, cursor);
        cursor = messageId.encode(data, cursor);
        cursor = transactionId.encode(data, cursor);
        cursor = participantReferenceNumber.encode(data, cursor);
        cursor = securitySymbol.encode(data, cursor);
        cursor = boloIndicator.encode(data, cursor);
        cursor = clearPriorOddLotQuotes.encode(data, cursor);
        cursor = countOfOddLotBidAppendages.encode(data, cursor);
        cursor = countOfOddLotOfferAppendages.encode(data, cursor);
        cursor = oddLotBidExtendedQuoteAppendage.encode(data, cursor);
        cursor = oddLotOfferExtendedQuoteAppendage.encode(data, cursor);
        if (bestOddLotBidAppendagePresent()) {
            cursor = bestOddLotBidAppendage.encode(data, cursor);
        }
        if (bestOddLotOfferAppendagePresent()) {
            cursor = bestOddLotOfferAppendage.encode(data, cursor);
        }
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        timestampField.clear();
        oddLotBidExtendedQuoteAppendage.clear();
        oddLotOfferExtendedQuoteAppendage.clear();
        bestOddLotBidAppendage.clear();
        bestOddLotOfferAppendage.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != countOfOddLotBidAppendages && field != countOfOddLotOfferAppendages && !field.isRecognized()) {
                return false;
            }
        }
        if (!oddLotBidExtendedQuoteAppendage.isRecognized()) {
            return false;
        }
        if (!oddLotOfferExtendedQuoteAppendage.isRecognized()) {
            return false;
        }
        if (bestOddLotBidAppendagePresent() && !bestOddLotBidAppendage.isRecognized()) {
            return false;
        }
        return !bestOddLotOfferAppendagePresent() || bestOddLotOfferAppendage.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != countOfOddLotBidAppendages && field != countOfOddLotOfferAppendages && !field.isValid()) {
                return false;
            }
        }
        if (!oddLotBidExtendedQuoteAppendage.isValid()) {
            return false;
        }
        if (!oddLotOfferExtendedQuoteAppendage.isValid()) {
            return false;
        }
        if (bestOddLotBidAppendagePresent() && !bestOddLotBidAppendage.isValid()) {
            return false;
        }
        if (bestOddLotOfferAppendagePresent() && !bestOddLotOfferAppendage.isValid()) {
            return false;
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        if (!participantId.isDecoded()) {
            return Optional.of(participantId);
        }
        if (!timestampField.isDecoded()) {
            return timestampField.failedAt();
        }
        if (!messageId.isDecoded()) {
            return Optional.of(messageId);
        }
        if (!transactionId.isDecoded()) {
            return Optional.of(transactionId);
        }
        if (!participantReferenceNumber.isDecoded()) {
            return Optional.of(participantReferenceNumber);
        }
        if (!securitySymbol.isDecoded()) {
            return Optional.of(securitySymbol);
        }
        if (!boloIndicator.isDecoded()) {
            return Optional.of(boloIndicator);
        }
        if (!clearPriorOddLotQuotes.isDecoded()) {
            return Optional.of(clearPriorOddLotQuotes);
        }
        if (!countOfOddLotBidAppendages.isDecoded()) {
            return Optional.of(countOfOddLotBidAppendages);
        }
        if (!countOfOddLotOfferAppendages.isDecoded()) {
            return Optional.of(countOfOddLotOfferAppendages);
        }
        if (!oddLotBidExtendedQuoteAppendage.isDecoded()) {
            return Optional.of(oddLotBidExtendedQuoteAppendage.failedEntry().flatMap(OddLotBidExtendedQuoteAppendageEntry::failedAt).orElse(countOfOddLotBidAppendages));
        }
        if (!oddLotOfferExtendedQuoteAppendage.isDecoded()) {
            return Optional.of(oddLotOfferExtendedQuoteAppendage.failedEntry().flatMap(OddLotOfferExtendedQuoteAppendageEntry::failedAt).orElse(countOfOddLotOfferAppendages));
        }
        if (!bestOddLotBidAppendage.isDecoded()) {
            return bestOddLotBidAppendage.failedAt();
        }
        if (!bestOddLotOfferAppendage.isDecoded()) {
            return bestOddLotOfferAppendage.failedAt();
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "ParticipantId" -> Optional.of(participantId);
            case "MessageId" -> Optional.of(messageId);
            case "TransactionId" -> Optional.of(transactionId);
            case "ParticipantReferenceNumber" -> Optional.of(participantReferenceNumber);
            case "SecuritySymbol" -> Optional.of(securitySymbol);
            case "BoloIndicator" -> Optional.of(boloIndicator);
            case "ClearPriorOddLotQuotes" -> Optional.of(clearPriorOddLotQuotes);
            case "CountOfOddLotBidAppendages" -> Optional.of(countOfOddLotBidAppendages);
            case "CountOfOddLotOfferAppendages" -> Optional.of(countOfOddLotOfferAppendages);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OddLotExtendedQuoteMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(oddLotBidExtendedQuoteAppendage.diffFields(message.oddLotBidExtendedQuoteAppendage));
        changed.addAll(oddLotOfferExtendedQuoteAppendage.diffFields(message.oddLotOfferExtendedQuoteAppendage));
        changed.addAll(bestOddLotBidAppendage.diffFields(message.bestOddLotBidAppendage));
        changed.addAll(bestOddLotOfferAppendage.diffFields(message.bestOddLotOfferAppendage));
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(", ");
            oddLotBidExtendedQuoteAppendage.toFormattedString(builder, options);
            builder.append(", ");
            oddLotOfferExtendedQuoteAppendage.toFormattedString(builder, options);
            if (bestOddLotBidAppendagePresent()) {
                builder.append(", ");
                bestOddLotBidAppendage.toFormattedString(builder, options);
            }
            if (bestOddLotOfferAppendagePresent()) {
                builder.append(", ");
                bestOddLotOfferAppendage.toFormattedString(builder, options);
            }
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
        oddLotBidExtendedQuoteAppendage.toFormattedString(builder, nested);
        oddLotOfferExtendedQuoteAppendage.toFormattedString(builder, nested);
        if (bestOddLotBidAppendagePresent()) {
            bestOddLotBidAppendage.toFormattedString(builder, nested);
        }
        if (bestOddLotOfferAppendagePresent()) {
            bestOddLotOfferAppendage.toFormattedString(builder, nested);
        }
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OddLotExtendedQuoteMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && oddLotBidExtendedQuoteAppendage.equals(message.oddLotBidExtendedQuoteAppendage) && oddLotOfferExtendedQuoteAppendage.equals(message.oddLotOfferExtendedQuoteAppendage) && bestOddLotBidAppendage.equals(message.bestOddLotBidAppendage) && bestOddLotOfferAppendage.equals(message.bestOddLotOfferAppendage);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, oddLotBidExtendedQuoteAppendage, oddLotOfferExtendedQuoteAppendage, bestOddLotBidAppendage, bestOddLotOfferAppendage);
    }
}
