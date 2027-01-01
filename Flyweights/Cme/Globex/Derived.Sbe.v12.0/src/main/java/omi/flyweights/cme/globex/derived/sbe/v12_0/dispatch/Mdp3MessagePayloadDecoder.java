package omi.flyweights.cme.globex.derived.sbe.v12_0.dispatch;

import omi.flyweights.cme.globex.derived.sbe.v12_0.messages.application.GlobalDayRoll;
import omi.flyweights.cme.globex.derived.sbe.v12_0.messages.application.MdIncrementalRefreshSpectrum;
import omi.flyweights.cme.globex.derived.sbe.v12_0.messages.application.MdIncrementalRefreshTicker;
import omi.flyweights.cme.globex.derived.sbe.v12_0.messages.application.MdSnapshotRefreshSpectrum;
import omi.flyweights.cme.globex.derived.sbe.v12_0.messages.application.MdSnapshotRefreshTicker;
import omi.flyweights.cme.globex.derived.sbe.v12_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class Mdp3MessagePayloadDecoder {

    private final MdIncrementalRefreshSpectrum mdIncrementalRefreshSpectrum = new MdIncrementalRefreshSpectrum();

    private final MdIncrementalRefreshTicker mdIncrementalRefreshTicker = new MdIncrementalRefreshTicker();

    private final MdSnapshotRefreshSpectrum mdSnapshotRefreshSpectrum = new MdSnapshotRefreshSpectrum();

    private final MdSnapshotRefreshTicker mdSnapshotRefreshTicker = new MdSnapshotRefreshTicker();

    private final GlobalDayRoll globalDayRoll = new GlobalDayRoll();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public Mdp3MessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.cme.globex.derived.sbe.v12_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 303L) {
            mdIncrementalRefreshSpectrum.wrap(buffer, offset, end);
            return mdIncrementalRefreshSpectrum;
        }
        if (templateId == 304L) {
            mdIncrementalRefreshTicker.wrap(buffer, offset, end);
            return mdIncrementalRefreshTicker;
        }
        if (templateId == 305L) {
            mdSnapshotRefreshSpectrum.wrap(buffer, offset, end);
            return mdSnapshotRefreshSpectrum;
        }
        if (templateId == 306L) {
            mdSnapshotRefreshTicker.wrap(buffer, offset, end);
            return mdSnapshotRefreshTicker;
        }
        if (templateId == 307L) {
            globalDayRoll.wrap(buffer, offset, end);
            return globalDayRoll;
        }
        return null;
    }
}
